package com.fare.fare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FareRequest {
    private String pickupLocation;
    private String dropLocation;
    private double distanceKm;
    private double durationMinutes;
    private boolean peakHour;
}
