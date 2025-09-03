package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "employees")
@Data
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    private String department;
    private double salary;

    @Column(unique = true)
    private String email;

    private String phone;
    private String address;
    private String position;
    private String dateOfJoining;
    private String manager;
    private String status;
    private String remarks;
    private String createdAt;
    private String updatedAt;
    private String createdBy;
    private String updatedBy;
    private String emergencyContact;
    private String bloodGroup;
}