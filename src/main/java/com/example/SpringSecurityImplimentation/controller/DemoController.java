package com.example.SpringSecurityImplimentation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/public")
    public String publicApi() {
        return "This is public";
    }

    @GetMapping("/user")
    public String userApi() {
        return "Hello USER";
    }

    @GetMapping("/admin")
    public String adminApi(){
        return "Hello ADMIN";
    }
}

