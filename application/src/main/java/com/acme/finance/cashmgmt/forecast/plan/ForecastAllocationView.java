package com.acme.finance.cashmgmt.forecast.plan;

/** How screens and exports show a forecast allocation. */
public record ForecastAllocationView(
        String codeText,
        String title,
        String localeText,
        String floorValue,
        String country,
        String descriptionText,
        String durationMinutes,
        String ownerId,
        String statusLabel) {}
