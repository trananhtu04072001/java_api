package com.example.java_api.controller;

import com.example.java_api.model.User;
import com.example.java_api.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired // Inject (tiêm) AuthService vào Controller
    private AuthService authService;
    @PostMapping("/login") // Định nghĩa phương thức POST tại /api/auth/login
    public ResponseEntity<?> login(@RequestBody User user) {
        boolean  isAuthenticated = authService.authenticate(user);
        if(isAuthenticated) {
            return ResponseEntity.ok("Đăng nhập thành công");
        } else {
            // Trả về HTTP 401 Unauthorized nếu thất bại
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Đăng nhập thất bại");
        }
    }
}
