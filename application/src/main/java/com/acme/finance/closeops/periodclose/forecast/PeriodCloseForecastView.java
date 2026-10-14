package com.acme.finance.closeops.periodclose.forecast;

/** How screens and exports show a period close forecast. */
public record PeriodCloseForecastView(
        String code,
        String name,
        String country,
        String maximumText,
        String sequence,
        String attemptsText,
        String statusLabel) {}
