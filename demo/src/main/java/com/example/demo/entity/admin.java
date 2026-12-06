package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity 
@Table(name = "ADMIN")

public class admin {
    @Id 
    @GeneratedValue(strategy  = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @JsonIgnore 
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "nama_lengkap", nullable = false, length = 100)
    private String namaLengkap;

    @Column(name = "role", nullable = false, length = 100)
    private String role;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "terakhir_login")
    private OffsetDateTime terakhirLogin;

    @Column(name = "dibuat_pada")
    private OffsetDateTime dibuatPada;

    public Integer getId() {
        return  id;
    }

    public void setId(Integer id){
        this.id = id;
    }

    public  String getUsername(){
        return username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String  email){
        this.email = email;
    }

    public String getPasswordHash(){
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash){
        this.passwordHash = passwordHash;
    }

    public String getNamaLengkap(){
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap){
        this.namaLengkap = namaLengkap;
    }

    public String getRole(){
        return role;
    }

    public void setRole(String role){
        this.role = role;
    }

    public Boolean getIsActive(){
        return isActive;
    }

    public void setIsActive(Boolean isActive){
        this.isActive = isActive;
    }

    public OffsetDateTime getTerakhirLogin(){
        return terakhirLogin;
    }

    public void setTerakhirLogin(OffsetDateTime terakhirLogin){
        this.terakhirLogin = terakhirLogin;
    }

    public OffsetDateTime getDibuatPada(){
        return dibuatPada;
    }

    public void setDibuatPada(OffsetDateTime dibuatPada){
        this.dibuatPada = dibuatPada;
    }
}

