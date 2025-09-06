package com.example.shipping;

import com.example.shipping.Shippingcompare;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShippingcompareRepository extends JpaRepository<Shippingcompare, Long> {
    Optional<Shippingcompare> findByTrackingNumber(String trackingNumber);
}

