package com.example.Task_Manager;

import org.springframework.stereotype.Component;

@Component
public class TokenUtil {

    public String generateToken(String username) {
        // Simple token (for learning)
        return "TOKEN_" + username + "_" + System.currentTimeMillis();
    }
}