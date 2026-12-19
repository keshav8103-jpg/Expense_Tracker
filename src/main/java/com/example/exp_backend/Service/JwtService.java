package com.example.exp_backend.Service;

import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService
{
   @Value("${jwt.secret}")
   private String secretKey;

   @Value("${jwt.expiration}")
   private long expirationTime;

   public String generateToken(String email)
   {
        SecretKey key=Keys.hmacShaKeyFor(
            Base64.getDecoder().decode(secretKey)
        );

        return Jwts.builder()
                    .subject(email)
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + expirationTime))
                    .signWith(key)
                    .compact();
   }

   private SecretKey getSigningKey()
   {
    return Keys.hmacShaKeyFor
        (
            Base64.getDecoder().decode(secretKey)
        );
   }

   public String extractEmail(String token)
   {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
   }
    public boolean validateToken(String token, String email)
    {
        try
        {
            String tokenEmail = extractEmail(token);

            return tokenEmail.equals(email);
        }
        catch(Exception e)
        {
            return false;
        }
    }
}   