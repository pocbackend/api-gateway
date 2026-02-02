package com.company.apigateway;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

    private static final String SECRET =
            "rF5n4k1A9H1Xr7JtKq2U5c8b9z7Z4Y3R1D2Q5F6A8B9C0D1E2F3==";

    private final Key key =
            Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET));

    public void validateToken(String token) {
        Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token); // throws exception if invalid
    }
}
