package com.example.shipping;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@Entity
public class Shippingcompare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Origin cannot be empty")
    private String origin;

    @NotBlank(message = "Destination cannot be empty")
    private String destination;

    @Min(value = 0, message = "Weight must be greater than 0")
    private double weight;

    @NotBlank(message = "Carrier cannot be empty")
    private String carrier;

    @Min(value = 0, message = "Cost must be positive")
    private double cost;

    @Min(value = 1, message = "Delivery days must be at least 1")
    private int deliveryDays;

    // tracking fields
    private String trackingNumber; // e.g., TRK-ABC12345
    private String status;         // PENDING, IN_TRANSIT, DELIVERED

    public Shippingcompare() { }

    public Shippingcompare(String origin, String destination, double weight, String carrier, double cost, int deliveryDays) {
        this.origin = origin;
        this.destination = destination;
        this.weight = weight;
        this.carrier = carrier;
        this.cost = cost;
        this.deliveryDays = deliveryDays;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
    public int getDeliveryDays() { return deliveryDays; }
    public void setDeliveryDays(int deliveryDays) { this.deliveryDays = deliveryDays; }
    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // --------------------
    // Global Exception Handler (kept per your earlier structure)
    // --------------------
    @ControllerAdvice
    public static class GlobalExceptionHandler {

        @ExceptionHandler(Exception.class)
        public ResponseEntity<Map<String, String>> handleGeneralException(Exception ex) {
            Map<String, String> response = new HashMap<>();
            response.put("error", ex.getMessage());
            response.put("status", "500");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
            Map<String, String> errors = new HashMap<>();
            ex.getBindingResult().getFieldErrors().forEach(err ->
                    errors.put(err.getField(), err.getDefaultMessage()));
            return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
        }

        @ExceptionHandler(com.example.shipping.ShippingcompareException.class)
        public ResponseEntity<Map<String, String>> handleCustomException(com.example.shipping.ShippingcompareException ex) {
            Map<String, String> response = new HashMap<>();
            response.put("error", ex.getMessage());
            response.put("status", "400");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
}
