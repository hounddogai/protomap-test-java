package com.acme.finance.cashmgmt.forecast.segment;

/** How screens and exports show a forecast estimate. */
public record ForecastEstimateView(
        String codeText,
        String title,
        String active,
        String tenorDays,
        String timezone,
        String statusLabel) {}
