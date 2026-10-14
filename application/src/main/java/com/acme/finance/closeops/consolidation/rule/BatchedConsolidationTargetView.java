package com.acme.finance.closeops.consolidation.rule;

/** How screens and exports show a batched consolidation target. */
public record BatchedConsolidationTargetView(
        String codeText,
        String title,
        String expiresAtText,
        String graceDaysText,
        String taxRate,
        String discountText,
        String statusLabel) {}
