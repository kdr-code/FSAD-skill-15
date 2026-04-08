package com.klu.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController 
{

@GetMapping("/dashboard")
@PreAuthorize("hasRole('ADMIN')")
public String dashboard()
{
return "Admin Dashboard API working";
}

@PostMapping("/add")
@PreAuthorize("hasRole('ADMIN')")
public String addEmployee()
{
return "Employee added successfully";
}

@DeleteMapping("/delete")
@PreAuthorize("hasRole('ADMIN')")
public String deleteEmployee()
{
return "Employee deleted successfully";
}

}