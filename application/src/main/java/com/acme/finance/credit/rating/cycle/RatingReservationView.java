package com.acme.finance.credit.rating.cycle;

/** How screens and exports show a rating reservation. */
public record RatingReservationView(
        String code,
        String titleText,
        String country,
        String description,
        String taxRateText,
        String weightText,
        String externalRef,
        String statusLabel) {}
