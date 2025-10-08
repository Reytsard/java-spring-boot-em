package com.rrdm.employeemanager.employee;

import com.rrdm.employeemanager.department.DEPARTMENT;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    String firstname;

    String lastname;

    LocalDateTime bdate;

    @Nonnull
    LocalDateTime dateOfHire;

    @Nullable
    LocalDateTime dateOfTermination;

    float salary;

    @Value("true")
    boolean isActive;

    @Enumerated(EnumType.STRING)
    DEPARTMENT department;

    public Employee() {
    }
}
