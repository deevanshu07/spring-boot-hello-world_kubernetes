package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Setter;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    public Long getId() { return id; }
    public String getName() { return name; }
}