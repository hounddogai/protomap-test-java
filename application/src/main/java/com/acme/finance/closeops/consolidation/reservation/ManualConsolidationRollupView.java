package com.acme.finance.closeops.consolidation.reservation;

/** How screens and exports show a manual consolidation rollup. */
public record ManualConsolidationRollupView(
        String codeText,
        String label,
        String visible,
        String startsAt,
        String categoryText,
        String statusLabel) {}
