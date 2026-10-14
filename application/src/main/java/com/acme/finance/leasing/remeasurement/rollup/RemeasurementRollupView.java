package com.acme.finance.leasing.remeasurement.rollup;

/** How screens and exports show a remeasurement rollup. */
public record RemeasurementRollupView(
        String code,
        String titleText,
        String floorValue,
        String retries,
        String windowDays,
        String ceiling,
        String graceDays,
        String statusLabel) {}
