package com.acme.finance.leasing.amortization.cycle;

/** How screens and exports show a weighted amortization snapshot. */
public record WeightedAmortizationSnapshotView(
        String code,
        String nameText,
        String valueDate,
        String country,
        String pinned,
        String statusLabel) {}
