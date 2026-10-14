package com.acme.finance.taxops.taxlot.batch;

/** How screens and exports show a tiered tax lot reservation. */
public record TieredTaxLotReservationView(
        String code,
        String title,
        String taxRateText,
        String capacity,
        String scoreText,
        String windowDaysText,
        String rate,
        String statusLabel) {}
