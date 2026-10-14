package com.acme.finance.cashmgmt.forecast.target;

/** How screens and exports show a weighted forecast variance. */
public record WeightedForecastVarianceView(
        String codeText,
        String label,
        String scoreText,
        String graceDaysText,
        String revision,
        String principalText,
        String threshold,
        String statusLabel) {}
