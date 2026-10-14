package com.acme.finance.cashmgmt.forecast.agreement;

/** How screens and exports show a seasonal forecast metric. */
public record SeasonalForecastMetricView(
        String code,
        String label,
        String graceDays,
        String taxRate,
        String externalRefText,
        String timezone,
        String statusLabel) {}
