package com.example.hwsecurity.Security;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;

@Component
public class JwtUtil {

    String secret = "mysecretmysecretmysecretmysecret";

    public String generateToken(String username) {

        return Jwts.builder()
         .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + 300000))
        .signWith(io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes()))
        .compact();
    }

    public String extractUsername(String token) {

        return Jwts.parserBuilder()
       .setSigningKey(io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes()))
       .build()
       .parseClaimsJws(token)
        .getBody()
       .getSubject();
    }
}