package com.acme.finance.fpna.variance.forecast;

/** How screens and exports show a variance reservation. */
public record VarianceReservationView(
        String code,
        String name,
        String revision,
        String country,
        String currencyText,
        String statusLabel) {}
