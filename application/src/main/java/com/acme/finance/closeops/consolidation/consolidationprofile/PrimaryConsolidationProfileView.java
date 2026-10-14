package com.acme.finance.closeops.consolidation.consolidationprofile;

/** How screens and exports show a primary consolidation profile. */
public record PrimaryConsolidationProfileView(
        String code,
        String title,
        String fxRate,
        String floorValue,
        String country,
        String minimum,
        String statusLabel) {}
