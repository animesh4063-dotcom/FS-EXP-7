package com.animesh.fs_exp_7.controller;

import com.animesh.fs_exp_7.security.JwtUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    // REQUIREMENT A: Login Endpoint to get JWT
    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> credentials) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(credentials.get("username"), credentials.get("password"))
        );
        return jwtUtil.generateToken(credentials.get("username"));
    }

    // REQUIREMENT C: Role-Based Access Control (RBAC) Test Endpoints
    @GetMapping("/user-data")
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public String getProtectedData() {
        return "SUCCESS: You have accessed a protected route with a valid JWT!";
    }

    @GetMapping("/admin-data")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String getAdminData() {
        return "SUCCESS: You have ADMIN privileges!";
    }
}