package com.acme.finance.revrec.schedule.agreement;

/** How screens and exports show a legacy schedule snapshot. */
public record LegacyScheduleSnapshotView(
        String code,
        String title,
        String notes,
        String summaryText,
        String active,
        String floorValue,
        String cost,
        String budgetText,
        String checksum,
        String country,
        String statusLabel) {}
