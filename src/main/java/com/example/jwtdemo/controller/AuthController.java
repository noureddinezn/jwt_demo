package com.example.jwtdemo.controller;

import com.example.jwtdemo.security.JwtService;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String username, @RequestParam String password) {
        return authenticateAndIssueToken(username, password);
    }

    @PostMapping(path = "/login", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> loginJson(@RequestBody Map<String, String> credentials) {
        return authenticateAndIssueToken(credentials.get("username"), credentials.get("password"));
    }

    private Map<String, String> authenticateAndIssueToken(String username, String password) {
        // 1. Validate username and password using AuthenticationManager
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        // 2. If authentication succeeds, generate a JWT token
        String token = jwtService.generateToken(username);

        // 3. Return the token in a JSON response
        return Map.of("token", token);
    }
}
