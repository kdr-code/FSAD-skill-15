package com.klu.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.*;

@Component
public class JwtUtil 
{

private final Key key =
Keys.hmacShaKeyFor("mysecretkeymysecretkeymysecretkey".getBytes());

public String generateToken(String username, String role)
{
Map<String, Object> claims = new HashMap<>();
claims.put("role", role);

return Jwts.builder()
.setClaims(claims)
.setSubject(username)
.setIssuedAt(new Date())
.setExpiration(new Date(System.currentTimeMillis() + 3600000))
.signWith(key)
.compact();
}

public String extractUsername(String token)
{
return getClaims(token).getSubject();
}

public boolean validateToken(String token, String username)
{
return extractUsername(token).equals(username) && !isTokenExpired(token);
}

private boolean isTokenExpired(String token)
{
return getClaims(token).getExpiration().before(new Date());
}

private Claims getClaims(String token)
{
return Jwts.parserBuilder()
.setSigningKey(key)
.build()
.parseClaimsJws(token)
.getBody();
}

}