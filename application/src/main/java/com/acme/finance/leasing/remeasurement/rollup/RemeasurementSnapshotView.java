package com.acme.finance.leasing.remeasurement.rollup;

/** How screens and exports show a remeasurement snapshot. */
public record RemeasurementSnapshotView(
        String code,
        String name,
        String graceDays,
        String ratio,
        String score,
        String valueDate,
        String titleText,
        String region,
        String statusLabel) {}
