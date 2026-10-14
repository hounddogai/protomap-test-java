package com.acme.finance.revrec.performanceobligation.milestone;

/** How screens and exports show a performance obligation snapshot. */
public record PerformanceObligationSnapshotView(
        String code,
        String title,
        String floorValue,
        String entityCode,
        String updatedAtText,
        String limit,
        String graceDaysText,
        String bookingDateText,
        String ratio,
        String priorityText,
        String statusLabel) {}
