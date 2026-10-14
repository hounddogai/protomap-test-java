package com.acme.finance.credit.exposure.forecast;

/** How screens and exports show a capped exposure forecast. */
public record CappedExposureForecastView(
        String code,
        String label,
        String bookingDate,
        String checksum,
        String quantity,
        String activeText,
        String taxRate,
        String source,
        String attemptsText,
        String externalRef,
        String categoryText,
        String statusLabel) {}
