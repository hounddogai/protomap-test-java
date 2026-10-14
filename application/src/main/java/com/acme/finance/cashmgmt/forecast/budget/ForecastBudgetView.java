package com.acme.finance.cashmgmt.forecast.budget;

/** How screens and exports show a forecast budget. */
public record ForecastBudgetView(
        String code,
        String label,
        String batchSize,
        String entityCodeText,
        String ownerId,
        String capacity,
        String score,
        String timezoneText,
        String country,
        String thresholdText,
        String statusLabel) {}
