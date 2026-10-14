package com.acme.finance.closeops.consolidation.reservation;

/** How screens and exports show a weighted consolidation estimate. */
public record WeightedConsolidationEstimateView(
        String code,
        String label,
        String priority,
        String visible,
        String threshold,
        String statusLabel) {}
