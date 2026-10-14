package com.acme.finance.leasing.remeasurement.rule;

/** How screens and exports show a scheduled remeasurement override. */
public record ScheduledRemeasurementOverrideView(
        String code,
        String nameText,
        String archivedText,
        String amountText,
        String expiresAt,
        String weightText,
        String interestRate,
        String countryText,
        String statusLabel) {}
