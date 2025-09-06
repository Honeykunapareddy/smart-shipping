package com.example.shipping;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/shipping")
public class ShippingcompareController {

    @Autowired
    private ShippingcompareService shippingService;

    // Get shipping options
    @GetMapping("/options")
    public List<Shippingcompare> getOptions(
            @RequestParam String origin,
            @RequestParam String destination,
            @RequestParam double weight) {
        return shippingService.getShippingOptions(origin, destination, weight);
    }

    // Confirm shipment and send tracking email
    @PostMapping("/confirm")
    public Map<String, String> confirm(@RequestBody Shippingcompare chosen,
                                       @RequestParam String email) {
        Shippingcompare saved = shippingService.confirmShipment(chosen, email);
        return Map.of("trackingNumber", saved.getTrackingNumber());
    }

    // Track by tracking number
    @GetMapping("/track")
    public Shippingcompare track(@RequestParam String trackingNumber) {
        return shippingService.track(trackingNumber);
    }
}
