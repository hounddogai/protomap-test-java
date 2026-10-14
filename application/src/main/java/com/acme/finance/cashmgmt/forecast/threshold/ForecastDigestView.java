package com.acme.finance.cashmgmt.forecast.threshold;

/** How screens and exports show a forecast digest. */
public record ForecastDigestView(
        String code,
        String label,
        String rateText,
        String phoneText,
        String localeText,
        String taxRate,
        String tenorDays,
        String exposure,
        String statusLabel) {}
