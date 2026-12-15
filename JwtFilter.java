package com.example.hwsecurity.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hwsecurity.Entity.Student;

public interface StudentRep extends JpaRepository<Student, Long> {
 Optional<Student> findByUsername(String username);

}