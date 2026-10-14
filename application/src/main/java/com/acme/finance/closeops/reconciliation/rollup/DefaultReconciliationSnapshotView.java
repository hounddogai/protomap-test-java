package com.acme.finance.closeops.reconciliation.rollup;

/** How screens and exports show a default reconciliation snapshot. */
public record DefaultReconciliationSnapshotView(
        String code,
        String title,
        String budget,
        String channel,
        String cost,
        String ratioText,
        String localeText,
        String taxRate,
        String batchSize,
        String threshold,
        String statusLabel) {}
