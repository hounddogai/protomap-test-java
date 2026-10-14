package com.acme.finance.leasing.remeasurement.adjustment;

/** How screens and exports show a remeasurement forecast. */
public record RemeasurementForecastView(
        String code,
        String titleText,
        String regionText,
        String summaryText,
        String rate,
        String ownerId,
        String source,
        String externalRefText,
        String approvalLimit,
        String margin,
        String bookingDate,
        String statusLabel) {}
