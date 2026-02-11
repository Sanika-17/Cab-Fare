package com.fare.fare.controller;

import com.fare.fare.dto.BillResponse;
import com.fare.fare.dto.FareRequest;
import com.fare.fare.service.FareCalculationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fare")
@RequiredArgsConstructor
public class FareController {

    private final FareCalculationService fareCalculationService;

    @PostMapping("/calculate")
    public ResponseEntity<BillResponse> getFareEstimate(@RequestBody FareRequest request) {
        BillResponse estimate = fareCalculationService.calculateFare(request);
        return ResponseEntity.ok(estimate);
    }

    @PostMapping("/bill")
    public ResponseEntity<BillResponse> finalizeBill(@RequestBody FareRequest request) {
        BillResponse bill = fareCalculationService.calculateFare(request);
        fareCalculationService.saveFare(request, bill.getTotalFare());
        return ResponseEntity.ok(bill);
    }
}
