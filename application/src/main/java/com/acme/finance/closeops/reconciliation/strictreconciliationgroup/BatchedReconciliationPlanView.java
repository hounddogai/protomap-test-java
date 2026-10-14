package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** How screens and exports show a batched reconciliation plan. */
public record BatchedReconciliationPlanView(
        String codeText,
        String title,
        String createdAtText,
        String source,
        String category,
        String statusLabel) {}
