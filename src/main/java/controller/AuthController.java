package com.example.online_banking_system.controller;

import com.example.online_banking_system.entity.User;
import com.example.online_banking_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.online_banking_system.dto.LoginRequest;
import com.example.online_banking_system.dto.LoginResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }
    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        String token = service.login(request);

        return new LoginResponse(token);
    }
}