package com.acme.finance.cashmgmt.forecast.plan;

/** How screens and exports show a forecast metric. */
public record ForecastMetricView(
        String code,
        String name,
        String ratioText,
        String counterparty,
        String rateText,
        String externalRef,
        String bookingDateText,
        String costText,
        String segmentText,
        String interestRate,
        String statusLabel) {}
