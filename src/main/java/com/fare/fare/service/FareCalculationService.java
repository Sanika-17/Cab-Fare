package com.fare.fare.service;

import com.fare.fare.dto.BillResponse;
import com.fare.fare.dto.FareRequest;
import com.fare.fare.entity.FareEntity;
import com.fare.fare.repository.FareRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FareCalculationService {

    private final FareRepository fareRepository;

    private static final double BASE_FARE = 50.0; // Flat base price
    private static final double RATE_PER_KM = 12.0; // ₹12 per KM
    private static final double RATE_PER_MINUTE = 2.0; // ₹2 per minute
    private static final double PEAK_SURGE_MULTIPLIER = 1.5;

    public BillResponse calculateFare(FareRequest request) {
        double distanceFare = request.getDistanceKm() * RATE_PER_KM;
        double timeFare = request.getDurationMinutes() * RATE_PER_MINUTE;
        double surgeMultiplier = request.isPeakHour() ? PEAK_SURGE_MULTIPLIER : 1.0;

        double totalFare = (BASE_FARE + distanceFare + timeFare) * surgeMultiplier;

        BillResponse response = new BillResponse();
        response.setBillId(UUID.randomUUID().toString());
        response.setBaseFare(BASE_FARE);
        response.setDistanceFare(distanceFare);
        response.setTimeFare(timeFare);
        response.setSurgeMultiplier(surgeMultiplier);
        response.setTotalFare(Math.round(totalFare * 100.0) / 100.0);
        response.setGeneratedAt(LocalDateTime.now());

        response.setReceiptText(generateReceiptText(request, response));

        return response;
    }

    public FareEntity saveFare(FareRequest request, double totalFare) {
        FareEntity entity = new FareEntity();
        entity.setPickupLocation(request.getPickupLocation());
        entity.setDropLocation(request.getDropLocation());
        entity.setDistanceKm(request.getDistanceKm());
        entity.setDurationMinutes(request.getDurationMinutes());
        entity.setTotalFare(totalFare);
        return fareRepository.save(entity);
    }

    private String generateReceiptText(FareRequest request, BillResponse response) {
        return String.format(
                "--- CAB FARE RECEIPT ---\n" +
                        "From: %s\n" +
                        "To: %s\n" +
                        "Distance: %.2f KM\n" +
                        "Duration: %.2f Mins\n" +
                        "------------------------\n" +
                        "Base Fare: ₹%.2f\n" +
                        "Distance Fare: ₹%.2f\n" +
                        "Time Fare: ₹%.2f\n" +
                        "Surge Multiplier: x%.1f\n" +
                        "------------------------\n" +
                        "TOTAL FARE: ₹%.2f\n" +
                        "Generated At: %s\n" +
                        "------------------------",
                request.getPickupLocation(),
                request.getDropLocation(),
                request.getDistanceKm(),
                request.getDurationMinutes(),
                response.getBaseFare(),
                response.getDistanceFare(),
                response.getTimeFare(),
                response.getSurgeMultiplier(),
                response.getTotalFare(),
                response.getGeneratedAt().toString());
    }
}
