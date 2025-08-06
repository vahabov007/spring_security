package com.vahabvahabov.spring_mvc_security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/showMyLoginPage")
    public String showLoginPage() {

        return "fancy-login";
    }

    @GetMapping("/access-denied")
    public String showAccessDeniedPage() {

        return "access-denied";
    }
}
