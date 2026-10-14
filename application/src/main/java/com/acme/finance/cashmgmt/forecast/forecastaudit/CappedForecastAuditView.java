package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** How screens and exports show a capped forecast audit. */
public record CappedForecastAuditView(
        String codeText,
        String nameText,
        String version,
        String summary,
        String checksumText,
        String timezone,
        String descriptionText,
        String capacity,
        String interestRateText,
        String notesText,
        String statusLabel) {}
