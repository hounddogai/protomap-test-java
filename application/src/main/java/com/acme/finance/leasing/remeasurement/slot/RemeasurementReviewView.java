package com.acme.finance.leasing.remeasurement.slot;

/** How screens and exports show a remeasurement review. */
public record RemeasurementReviewView(
        String code,
        String title,
        String tenorDaysText,
        String endsAtText,
        String ledgerCode,
        String capacity,
        String description,
        String unitText,
        String startsAt,
        String statusLabel) {}
