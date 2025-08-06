package com.vahabvahabov.spring_mvc_security.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.password.PasswordEncoder; // PasswordEncoder interfeysi üçün import
import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class DemoSecurityConfig {

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource) {
        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        jdbcUserDetailsManager.setUsersByUsernameQuery(
                "select user_id, pw, active from members where user_id = ?");

        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(
                "select user_id, role from roles where user_id = ?");

        return jdbcUserDetailsManager;
    }




    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(configurer ->
                        configurer
                                // "/" yolu "EMPLOYEE" roluna malik istifadəçilər üçün icazəlidir
                                .requestMatchers("/").hasRole("EMPLOYEE")
                                // "/leaders/**" yolları "MANAGER" roluna malik istifadəçilər üçün icazəlidir
                                .requestMatchers("/leaders/**").hasRole("MANAGER")
                                // "/systems/**" yolları "ADMIN" roluna malik istifadəçilər üçün icazəlidir
                                .requestMatchers("/systems/**").hasRole("ADMIN")
                                // Qalan bütün sorğular üçün autentifikasiya tələb olunur
                                .anyRequest().authenticated()
                )
                // Form əsaslı giriş konfiqurasiyası
                .formLogin(form ->
                        form
                                // Xüsusi giriş səhifəsi
                                .loginPage("/showMyLoginPage")
                                // Giriş sorğularının emal olunacağı URL
                                .loginProcessingUrl("/authenticateTheUser")
                                // Giriş səhifəsinə bütün istifadəçilər üçün icazə verilir
                                .permitAll()
                )
                // Çıxış (logout) konfiqurasiyası
                .logout(logout -> {
                    // Çıxışa bütün istifadəçilər üçün icazə verilir
                    logout.permitAll();
                })
                // Giriş icazəsi rədd edildikdə yönləndiriləcək səhifə
                .exceptionHandling(configurer ->
                        configurer.accessDeniedPage("/access-denied")
                );

        return http.build();
    }
}
