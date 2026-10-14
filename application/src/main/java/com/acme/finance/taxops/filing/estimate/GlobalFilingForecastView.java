package com.acme.finance.taxops.filing.estimate;

/** How screens and exports show a global filing forecast. */
public record GlobalFilingForecastView(
        String code,
        String titleText,
        String contactEmailText,
        String taxRate,
        String checksumText,
        String threshold,
        String endsAt,
        String startsAt,
        String ownerId,
        String scoreText,
        String statusLabel) {}
