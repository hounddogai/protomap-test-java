package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** How screens and exports show a remeasurement draft. */
public record RemeasurementDraftView(
        String code,
        String nameText,
        String score,
        String visible,
        String principalText,
        String updatedAt,
        String maximum,
        String statusLabel) {}
