package com.example.hwsecurity.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.hwsecurity.Entity.Student;
import com.example.hwsecurity.Repository.StudentRep;

@Service
public class StudentService implements UserDetailsService {

 @Autowired
 private StudentRep repo;

 @Autowired
 private PasswordEncoder encoder;

 public Student register(Student student) {

 student.setPassword(encoder.encode(student.getPassword()));
 return repo.save(student);
    }

    @Override
    public UserDetails loadUserByUsername(String username) {

    Student student = repo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Student Not Found"));

    return org.springframework.security.core.userdetails.User
         .withUsername(student.getUsername())
         .password(student.getPassword())
         .roles(student.getRole())
         .build();
    }
}