package com.acme.finance.closeops.consolidation.review;

/** How screens and exports show a pending consolidation draft. */
public record PendingConsolidationDraftView(
        String codeText,
        String label,
        String limit,
        String ceiling,
        String rate,
        String createdAtText,
        String capacity,
        String statusLabel) {}
