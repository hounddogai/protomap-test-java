package com.acme.finance.cashmgmt.forecast.slot;

/** How screens and exports show a forecast record. */
public record ForecastRecordView(
        String code,
        String title,
        String weight,
        String segmentText,
        String tenorDays,
        String statusLabel) {}
