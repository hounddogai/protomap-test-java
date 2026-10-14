package com.acme.finance.cashmgmt.sweep.cycle;

/** How screens and exports show a sweep snapshot. */
public record SweepSnapshotView(
        String codeText,
        String name,
        String principal,
        String checksum,
        String versionText,
        String reviewer,
        String fxRateText,
        String statusLabel) {}
