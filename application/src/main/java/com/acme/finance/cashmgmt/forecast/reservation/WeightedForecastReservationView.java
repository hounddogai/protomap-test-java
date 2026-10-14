package com.acme.finance.cashmgmt.forecast.reservation;

/** How screens and exports show a weighted forecast reservation. */
public record WeightedForecastReservationView(
        String code,
        String labelText,
        String amount,
        String externalRef,
        String durationMinutes,
        String discount,
        String channel,
        String reviewer,
        String statusLabel) {}
