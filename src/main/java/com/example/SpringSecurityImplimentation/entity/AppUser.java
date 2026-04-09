package com.example.SpringSecurityImplimentation.entity;

import jakarta.persistence.*;


@Entity
public class AppUser {

    @Id
    @GeneratedValue
    private Long id;

    private String username;

    private String password;

    private String role;

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setUsername(String admin) {
        this.username = admin;
    }
}

