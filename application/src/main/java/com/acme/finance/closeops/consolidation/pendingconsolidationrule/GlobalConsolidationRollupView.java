package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

/** How screens and exports show a global consolidation rollup. */
public record GlobalConsolidationRollupView(
        String code,
        String title,
        String attempts,
        String notes,
        String summary,
        String approvalLimit,
        String unit,
        String limit,
        String statusLabel) {}
