package com.acme.finance.leasing.remeasurement.allocation;

/** How screens and exports show a remeasurement assignment. */
public record RemeasurementAssignmentView(
        String code,
        String name,
        String reviewer,
        String capacity,
        String source,
        String score,
        String statusLabel) {}
