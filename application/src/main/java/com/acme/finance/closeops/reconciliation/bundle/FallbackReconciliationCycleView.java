package com.acme.finance.closeops.reconciliation.bundle;

/** How screens and exports show a fallback reconciliation cycle. */
public record FallbackReconciliationCycleView(
        String code,
        String name,
        String thresholdText,
        String summary,
        String maximum,
        String notesText,
        String statusLabel) {}
