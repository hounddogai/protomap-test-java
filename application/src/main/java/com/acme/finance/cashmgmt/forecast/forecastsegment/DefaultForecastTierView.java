package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** How screens and exports show a default forecast tier. */
public record DefaultForecastTierView(
        String code,
        String label,
        String principal,
        String visible,
        String quantityText,
        String statusLabel) {}
