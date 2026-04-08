package com.klu.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController 
{

@GetMapping("/profile")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public String profile()
{
return "User Profile API working";
}

}