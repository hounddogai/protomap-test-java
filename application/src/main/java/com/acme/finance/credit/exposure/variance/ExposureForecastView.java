package com.acme.finance.credit.exposure.variance;

/** How screens and exports show a exposure forecast. */
public record ExposureForecastView(
        String code,
        String name,
        String bookingDate,
        String graceDaysText,
        String statusLabel) {}
