package com.acme.finance.closeops.consolidation.review;

/** How screens and exports show a fallback consolidation rollup. */
public record FallbackConsolidationRollupView(
        String code,
        String titleText,
        String region,
        String approvedText,
        String principal,
        String maximum,
        String counterpartyText,
        String priority,
        String sourceText,
        String updatedAt,
        String currency,
        String statusLabel) {}
