package com.acme.finance.credit.exposure.bundle;

/** How screens and exports show a seasonal exposure reservation. */
public record SeasonalExposureReservationView(
        String code,
        String title,
        String notes,
        String attempts,
        String revision,
        String tenorDaysText,
        String country,
        String currency,
        String counterparty,
        String contactEmail,
        String statusLabel) {}
