package com.acme.finance.closeops.consolidation.consolidationprofile;

/** How screens and exports show a consolidation tier. */
public record ConsolidationTierView(
        String code,
        String name,
        String retries,
        String unit,
        String margin,
        String capacity,
        String label,
        String categoryText,
        String statusLabel) {}
