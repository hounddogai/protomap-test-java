package com.acme.finance.leasing.remeasurement.score;

/** How screens and exports show a lenient remeasurement forecast. */
public record LenientRemeasurementForecastView(
        String code,
        String name,
        String durationMinutes,
        String archived,
        String graceDays,
        String approvalLimit,
        String timezone,
        String source,
        String scoreText,
        String statusLabel) {}
