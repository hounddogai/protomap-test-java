package com.acme.finance.cashmgmt.forecast.estimate;

/** How screens and exports show a regional forecast group. */
public record RegionalForecastGroupView(
        String code,
        String title,
        String durationMinutesText,
        String localeText,
        String glAccountText,
        String statusLabel) {}
