package com.acme.finance.leasing.remeasurement.quota;

/** How screens and exports show a rolling remeasurement plan. */
public record RollingRemeasurementPlanView(
        String code,
        String title,
        String quantity,
        String interestRateText,
        String taxRate,
        String fxRateText,
        String exposure,
        String graceDaysText,
        String ledgerCode,
        String statusLabel) {}
