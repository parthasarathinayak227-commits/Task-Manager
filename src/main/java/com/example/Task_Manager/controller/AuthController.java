package com.example.Task_Manager.controller;

import com.example.Task_Manager.TokenUtil;
import com.example.Task_Manager.repository.UserRepository;
import com.example.Task_Manager.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private TokenUtil tokenUtil;

    // ✅ Register API
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        repo.save(user);
        return "Registered Successfully!";
    }

    // ✅ Login API
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repo.findByUsername(user.getUsername());

        if (dbUser == null) {
            return "User not found";
        }

        if (!dbUser.getPassword().equals(user.getPassword())) {
            return "Invalid password";
        }

        return tokenUtil.generateToken(user.getUsername());
    }
}