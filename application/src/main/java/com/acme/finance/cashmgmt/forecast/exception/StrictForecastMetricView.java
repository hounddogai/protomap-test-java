package com.acme.finance.cashmgmt.forecast.exception;

/** How screens and exports show a strict forecast metric. */
public record StrictForecastMetricView(
        String code,
        String titleText,
        String invoiceRef,
        String rateText,
        String label,
        String sequence,
        String description,
        String expiresAt,
        String nameText,
        String statusLabel) {}
