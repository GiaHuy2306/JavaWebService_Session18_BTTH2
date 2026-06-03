package com.btth2.controller;


import com.btth2.model.dto.request.LoginRequest;
import com.btth2.model.dto.request.RegisterRequest;
import com.btth2.model.entity.User;
import com.btth2.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            // Chuyển DTO thành Entity để xử lý trong Service
            User user = User.builder()
                    .phone(request.getPhone())
                    .password(request.getPassword())
                    .email(request.getEmail())
                    .role(request.getRole() != null ? request.getRole() : "ROLE_USER")
                    .build();

            String result = authService.register(user);
            return ResponseEntity.ok(Map.of("message", result));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Map<String, String> tokens = authService.login(request.getEmail(), request.getPassword());
            return ResponseEntity.ok(tokens); // Trả về dạng JSON { "accessToken": "...", "refreshToken": "..." }
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(Map.of("error", e.getMessage()));
        }
    }
}

