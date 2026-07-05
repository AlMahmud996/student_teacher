package com.penta.student_teacher.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/students/dashboard")
    public ResponseEntity<String> studentDashboard(Authentication authentication) {
        return ResponseEntity.ok("Welcome Student: " + authentication.getName());
    }

    @GetMapping("/teachers/dashboard")
    public ResponseEntity<String> teacherDashboard(Authentication authentication) {
        return ResponseEntity.ok("Welcome Teacher: " + authentication.getName());
    }

    @GetMapping("/profile")
    public ResponseEntity<String> profile(Authentication authentication) {
        return ResponseEntity.ok("Profile: " + authentication.getName()
                + " | Role: " + authentication.getAuthorities());
    }
}
