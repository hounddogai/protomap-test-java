package com.acme.finance.leasing.remeasurement.policy;

/** How screens and exports show a remeasurement summary. */
public record RemeasurementSummaryView(
        String code,
        String titleText,
        String score,
        String floorValue,
        String visible,
        String sequence,
        String version,
        String graceDays,
        String priorityText,
        String statusLabel) {}
