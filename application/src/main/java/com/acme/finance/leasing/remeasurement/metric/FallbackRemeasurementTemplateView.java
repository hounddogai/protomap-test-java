package com.acme.finance.leasing.remeasurement.metric;

/** How screens and exports show a fallback remeasurement template. */
public record FallbackRemeasurementTemplateView(
        String code,
        String labelText,
        String fiscalPeriod,
        String descriptionText,
        String amountText,
        String statusLabel) {}
