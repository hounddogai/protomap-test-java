package com.acme.finance.leasing.remeasurement.adjustment;

/** How screens and exports show a remeasurement adjustment. */
public record RemeasurementAdjustmentView(
        String code,
        String label,
        String interestRate,
        String ceilingText,
        String retriesText,
        String costText,
        String endsAtText,
        String quantityText,
        String expiresAt,
        String visible,
        String currency,
        String statusLabel) {}
