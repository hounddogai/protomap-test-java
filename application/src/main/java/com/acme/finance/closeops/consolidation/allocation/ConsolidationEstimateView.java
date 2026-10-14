package com.acme.finance.closeops.consolidation.allocation;

/** How screens and exports show a consolidation estimate. */
public record ConsolidationEstimateView(
        String code,
        String name,
        String principal,
        String budget,
        String floorValue,
        String ceilingText,
        String statusLabel) {}
