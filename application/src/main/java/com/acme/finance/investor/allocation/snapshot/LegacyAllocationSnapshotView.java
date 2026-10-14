package com.acme.finance.investor.allocation.snapshot;

/** How screens and exports show a legacy allocation snapshot. */
public record LegacyAllocationSnapshotView(
        String code,
        String title,
        String summary,
        String channel,
        String windowDays,
        String createdAt,
        String limit,
        String revision,
        String priorityText,
        String exposure,
        String statusLabel) {}
