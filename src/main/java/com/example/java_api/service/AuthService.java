package com.example.java_api.service;

import com.example.java_api.model.User;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    public boolean authenticate(User user) {
        String username = user.getUsername();
        String password = user.getPassword();
        if (username.equals("admin") && password.equals("admin")) {
            return true;
        }
        return false;
    }
}
