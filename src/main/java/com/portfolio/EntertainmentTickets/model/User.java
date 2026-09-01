package com.portfolio.EntertainmentTickets.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity //tabela do banco de dados
@Table(name = "tb_users")
public class User {

    @Id //chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) //gerar id automaticamente
    private Long id;

    @Column(nullable = false, length = 100)
    private String fullName;

    //unique = true - impede cadastro de emails duplicados
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String passwordHash;


    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public User(){
    }

    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPasswordHash(){
        return passwordHash;
    }
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
}