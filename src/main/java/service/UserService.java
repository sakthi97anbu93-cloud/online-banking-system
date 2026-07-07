package com.example.online_banking_system.service;

import com.example.online_banking_system.entity.User;
import com.example.online_banking_system.repository.UserRepository;
import com.example.online_banking_system.dto.LoginRequest;
import com.example.online_banking_system.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(User user) {

        user.setPassword(
                passwordEncoder.encode(
                        user.getPassword()));

        return repository.save(user);
    }
    public String login(LoginRequest request) {

        User user =
                repository.findByUsername(
                        request.getUsername());

        if(user == null) {
            return "Invalid Username";
        }

        boolean match =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword());

        if(!match) {
            return "Invalid Password";
        }

        return jwtUtil.generateToken(
                user.getUsername());
    }
}