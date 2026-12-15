package com.antonio_formisano.portfolio.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "admins")
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    @Column (nullable = false, length = 100, unique = true)
    private String email;
    @Setter
    @Column (nullable = false, length = 60)
    private String passwordHash;
    @Column (nullable=false, updatable= false)
    @CreationTimestamp
    private LocalDateTime createdAt;
}
