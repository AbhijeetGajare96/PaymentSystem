package com.programming.paymentsystem.controller;


import com.programming.paymentsystem.dto.PaymentRequest;
import com.programming.paymentsystem.dto.PaymentResponse;
import com.programming.paymentsystem.dto.PaymentSessionResponse;
import com.programming.paymentsystem.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @PostMapping(value = "/payment-sessions")
    public PaymentSessionResponse createSession() {
        return service.createSession();
    }

    @PostMapping(value = "/payments")
    public PaymentResponse makePayment(@RequestHeader("Idempotency-Key") String idempotencyKey,
                                       @RequestBody PaymentRequest request) {
        try {
            return service.processPayment(request, idempotencyKey);
        } catch (Exception e) {
            System.err.println("Error during processing payment: " + e.getMessage());
            return new PaymentResponse(e.getMessage());
        }
    }

}