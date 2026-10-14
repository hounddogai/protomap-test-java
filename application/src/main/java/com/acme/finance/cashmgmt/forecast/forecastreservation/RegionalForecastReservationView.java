package com.acme.finance.cashmgmt.forecast.forecastreservation;

/** How screens and exports show a regional forecast reservation. */
public record RegionalForecastReservationView(
        String code,
        String nameText,
        String durationMinutes,
        String rate,
        String sequence,
        String fxRate,
        String maximum,
        String statusLabel) {}
