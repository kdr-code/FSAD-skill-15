package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.klu.dto.LoginRequest;
import com.klu.model.User;
import com.klu.repository.UserRepository;
import com.klu.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController 
{

@Autowired
private JwtUtil jwtUtil;

@Autowired
private UserRepository userRepository;

@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request) 
{

User user = userRepository.findByUsername(request.getUsername());

if(user == null || !user.getPassword().equals(request.getPassword())) 
{
return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
.body("Invalid username or password");
}

String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

return ResponseEntity.ok(token);

}

}