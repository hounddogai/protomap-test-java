package com.acme.finance.credit.exposure.snapshot;

/** How screens and exports show a exposure snapshot. */
public record ExposureSnapshotView(
        String codeText,
        String name,
        String floorValue,
        String budget,
        String ledgerCodeText,
        String interestRate,
        String labelText,
        String statusLabel) {}
