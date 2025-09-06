package com.example.shipping;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ShippingcompareService {

    @Autowired
    private ShippingcompareRepository repository;

    @Autowired
    private EmailService emailService;

    public List<Shippingcompare> getShippingOptions(String origin, String destination, double weight) {
        if (weight <= 0) throw new ShippingcompareException("Weight must be > 0");

        List<Shippingcompare> options = new ArrayList<>();
        options.add(new Shippingcompare(origin, destination, weight, "FedEx", weight * 5.0, 3));
        options.add(new Shippingcompare(origin, destination, weight, "USPS", weight * 4.0, 5));
        options.add(new Shippingcompare(origin, destination, weight, "DHL", weight * 6.0, 2));

        repository.saveAll(options);
        return options;
    }

    public Shippingcompare confirmShipment(Shippingcompare chosen, String email) {
        chosen.setTrackingNumber(generateTracking());
        chosen.setStatus("PENDING");
        Shippingcompare saved = repository.save(chosen);

        // Send email notification
        if (email != null && !email.isBlank()) {
            emailService.sendTrackingEmail(email, saved.getTrackingNumber());
        }
        return saved;
    }

    public Shippingcompare track(String trackingNumber) {
        Optional<Shippingcompare> opt = repository.findByTrackingNumber(trackingNumber);
        return opt.orElseThrow(() -> new ShippingcompareException("Tracking number not found"));
    }

    private String generateTracking() {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        SecureRandom rand = new SecureRandom();
        StringBuilder sb = new StringBuilder("TRK-");
        for (int i = 0; i < 7; i++) sb.append(alphabet.charAt(rand.nextInt(alphabet.length())));
        return sb.toString();
    }
}
