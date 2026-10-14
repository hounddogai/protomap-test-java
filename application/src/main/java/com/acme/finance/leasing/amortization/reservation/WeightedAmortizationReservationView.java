package com.acme.finance.leasing.amortization.reservation;

/** How screens and exports show a weighted amortization reservation. */
public record WeightedAmortizationReservationView(
        String code,
        String title,
        String capacity,
        String limit,
        String updatedAt,
        String bookingDateText,
        String countryText,
        String statusLabel) {}
