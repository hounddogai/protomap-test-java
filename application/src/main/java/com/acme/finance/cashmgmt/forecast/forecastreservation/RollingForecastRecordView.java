package com.acme.finance.cashmgmt.forecast.forecastreservation;

/** How screens and exports show a rolling forecast record. */
public record RollingForecastRecordView(
        String code,
        String title,
        String priority,
        String checksum,
        String score,
        String capacity,
        String ledgerCode,
        String taxRate,
        String version,
        String externalRefText,
        String statusLabel) {}
