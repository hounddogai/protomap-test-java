package com.acme.finance.closeops.reconciliation.threshold;

/** How screens and exports show a fallback reconciliation request. */
public record FallbackReconciliationRequestView(
        String code,
        String title,
        String sourceText,
        String label,
        String budget,
        String batchSizeText,
        String minimumText,
        String principal,
        String summary,
        String statusLabel) {}
