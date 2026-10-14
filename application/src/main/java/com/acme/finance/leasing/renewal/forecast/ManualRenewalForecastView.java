package com.acme.finance.leasing.renewal.forecast;

/** How screens and exports show a manual renewal forecast. */
public record ManualRenewalForecastView(
        String code,
        String nameText,
        String fxRate,
        String priorityText,
        String interestRate,
        String statusLabel) {}
