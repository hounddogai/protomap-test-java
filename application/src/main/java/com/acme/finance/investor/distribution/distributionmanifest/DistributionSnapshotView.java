package com.acme.finance.investor.distribution.distributionmanifest;

/** How screens and exports show a distribution snapshot. */
public record DistributionSnapshotView(
        String codeText,
        String title,
        String archivedText,
        String visible,
        String capacity,
        String statusLabel) {}
