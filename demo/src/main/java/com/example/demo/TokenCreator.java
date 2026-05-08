package com.example.demo;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

public class TokenCreator {

    // Secret key for signing
    private static final SecretKey key =
            Keys.hmacShaKeyFor("my-secret-key-my-secret-key-123456".getBytes());

    public static String createToken(String username) {

        long now = System.currentTimeMillis();

        return Jwts.builder()
            .setSubject(username)                  // sub
                .setIssuedAt(new Date(now))               // iat
                .setExpiration(new Date(now + 3600000))   // exp (1 hour)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();                            // returns String
    }
}