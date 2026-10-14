package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** How screens and exports show a forecast milestone. */
public record ForecastMilestoneView(
        String codeText,
        String title,
        String costCenter,
        String weight,
        String principal,
        String budget,
        String reviewer,
        String statusLabel) {}
