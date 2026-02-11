package com.fare.fare.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "fares")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FareEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String pickupLocation;
    private String dropLocation;
    private double distanceKm;
    private double durationMinutes;
    private double totalFare;
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
