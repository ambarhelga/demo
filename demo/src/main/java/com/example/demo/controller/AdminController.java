package com.example.demo.controller;

import com.example.demo.entity.admin;
import com.example.demo.repository.AdminRepository;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController 
@RequestMapping("/api/admin")

public class AdminController {
    private final AdminRepository adminRepository;

    public AdminController(AdminRepository adminRepository){
        this.adminRepository = adminRepository;
    }

    @GetMapping 
    public List<admin> getAllAdmin(){
        return adminRepository.findAll();
    }
    
}
