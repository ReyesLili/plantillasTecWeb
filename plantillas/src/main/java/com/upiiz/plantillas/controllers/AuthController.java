package com.upiiz.plantillas.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("auth")

public class AuthController {
    //De las plantillas buscar
    //la carpeta de CSS
    //La carpeta de JS
    //La carpeta de plugins

    //http://localhost:8080/auth/login
    @GetMapping("/login")
    public String login(){
        return "login";
    }

    //http://localhost:8080/auth/registrer
    @GetMapping("/register")
    public String register(){
        return "register";
    }

    //http://localhost:8080/auth/forgot-password
    @GetMapping("/forgot")
    public String forgotPassword(){
        return "forgot-password";
    }
}
