package com.acme.finance.closeops.reconciliation.estimate;

/** How screens and exports show a batched reconciliation snapshot. */
public record BatchedReconciliationSnapshotView(
        String code,
        String name,
        String notes,
        String visibleText,
        String pinnedText,
        String archived,
        String thresholdText,
        String minimum,
        String statusLabel) {}
