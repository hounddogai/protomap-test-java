package com.acme.finance.regreport.filing.snapshot;

/** How screens and exports show a regional filing snapshot. */
public record RegionalFilingSnapshotView(
        String code,
        String label,
        String valueDate,
        String fxRate,
        String startsAtText,
        String sequence,
        String cost,
        String approved,
        String minimumText,
        String contactEmailText,
        String ownerId,
        String statusLabel) {}
