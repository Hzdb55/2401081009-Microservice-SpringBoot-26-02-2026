package com.alvin.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alvin.auth.dto.AuthResponse;
import com.alvin.auth.dto.LoginRequest;
import com.alvin.auth.dto.RegisterRequest;
import com.alvin.auth.model.User;
import com.alvin.auth.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest loginRequest
    ) {

        System.out.println("========== LOGIN MASUK ==========");

        try {

            String token =
                    authService.authenticate(loginRequest);

            User user =
                    authService.getCurrentUser(
                            loginRequest.getUsername()
                    );

            AuthResponse response =
                    new AuthResponse(
                            token,
                            "Bearer",
                            user.getUsername(),
                            user.getEmail(),
                            user.getRole(),
                            86400000L
                    );

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Login gagal: " + e.getMessage());
        }
    }

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest registerRequest
    ) {

        System.out.println("========== REGISTER MASUK ==========");

        try {

            User user =
                    authService.register(registerRequest);

            System.out.println("========== REGISTER BERHASIL ==========");

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(user);

        } catch (Exception e) {

            System.out.println("========== REGISTER ERROR ==========");
            e.printStackTrace();

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // VALIDATE TOKEN
    @PostMapping("/validate")
    public ResponseEntity<?> validateToken(
            @RequestHeader("Authorization")
            String authHeader
    ) {

        System.out.println("========== VALIDATE TOKEN ==========");

        try {

            if (
                    authHeader != null
                    &&
                    authHeader.startsWith("Bearer ")
            ) {

                String token =
                        authHeader.substring(7);

                Boolean isValid =
                        authService.validateToken(token);

                return ResponseEntity.ok(isValid);
            }

            return ResponseEntity
                    .badRequest()
                    .body("Invalid token format");

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Token invalid");
        }
    }

    // USER TEST
    @GetMapping("/user/test")
    public ResponseEntity<?> userTest() {

        System.out.println("========== USER TEST ==========");

        return ResponseEntity.ok(
                "USER endpoint berhasil diakses"
        );
    }

    // ADMIN TEST
    @GetMapping("/admin/test")
    public ResponseEntity<?> adminTest() {

        System.out.println("========== ADMIN TEST ==========");

        return ResponseEntity.ok(
                "ADMIN endpoint berhasil diakses"
        );
    }
}