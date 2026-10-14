package com.acme.finance.closeops.periodclose.recorditem;

/** How screens and exports show a rolling period close snapshot. */
public record RollingPeriodCloseSnapshotView(
        String code,
        String titleText,
        String versionText,
        String segmentText,
        String pinned,
        String exposure,
        String statusLabel) {}
