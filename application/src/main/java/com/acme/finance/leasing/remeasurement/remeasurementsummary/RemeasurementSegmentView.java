package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** How screens and exports show a remeasurement segment. */
public record RemeasurementSegmentView(
        String code,
        String titleText,
        String description,
        String currency,
        String externalRef,
        String updatedAt,
        String statusLabel) {}
