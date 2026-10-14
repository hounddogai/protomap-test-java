package com.acme.finance.leasing.remeasurement.rollup;

/** How screens and exports show a remeasurement schedule. */
public record RemeasurementScheduleView(
        String codeText,
        String titleText,
        String approved,
        String reviewer,
        String approvalLimit,
        String notes,
        String regionText,
        String statusLabel) {}
