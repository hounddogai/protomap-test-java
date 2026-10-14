package com.acme.finance.investor.distribution.snapshot;

/** How screens and exports show a seasonal distribution snapshot. */
public record SeasonalDistributionSnapshotView(
        String code,
        String label,
        String summary,
        String active,
        String attempts,
        String statusLabel) {}
