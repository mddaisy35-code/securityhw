package com.example.hwsecurity.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

import com.example.hwsecurity.Entity.Student;
import com.example.hwsecurity.Security.JwtUtil;
import com.example.hwsecurity.Service.StudentService;

@RestController
@RequestMapping("/api")
public class Login {

@Autowired
 private StudentService service;

 @Autowired
 private AuthenticationManager authManager;

@Autowired
 private JwtUtil jwtUtil;

 @PostMapping("/register")
 public String register(@RequestBody Student student) {
        service.register(student);
        return "Student registered";
    }

 @PostMapping("/auth/login")
 public String login(@RequestBody Student student) {
        try {
            authManager.authenticate(
        new UsernamePasswordAuthenticationToken(
          student.getUsername(),
         student.getPassword()));
        } 
        
        catch (Exception e) {
        return "Login Failed";
        }

        return jwtUtil.generateToken(student.getUsername());
    }

 @GetMapping("/user")
public String user() {
    return "Hello Student";
    }

@GetMapping("/admin")
public String admin() {
     return "Hello Admin";
    }
}