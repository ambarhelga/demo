package com.example.demo.repository;

import com.example.demo.entity.admin;
import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<admin, Integer>{
    Optional<admin> findByUsername(String username);
    Optional<admin> findByEmail(String email);
    
}
