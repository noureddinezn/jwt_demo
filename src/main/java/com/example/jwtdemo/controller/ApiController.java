package com.example.jwtdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/user")
    public String userEndpoint() {
        return "Hello USER! You have access to /api/user.";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Hello ADMIN! You have access to /api/admin.";
    }
}