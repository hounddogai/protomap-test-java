package com.acme.finance.cashmgmt.forecast.target;

/** How screens and exports show a rolling forecast target. */
public record RollingForecastTargetView(
        String codeText,
        String label,
        String revision,
        String interestRateText,
        String taxRate,
        String statusLabel) {}
