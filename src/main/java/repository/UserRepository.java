package com.example.online_banking_system.repository;

import com.example.online_banking_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
        extends JpaRepository<User,Integer> {

    User findByUsername(String username);
}