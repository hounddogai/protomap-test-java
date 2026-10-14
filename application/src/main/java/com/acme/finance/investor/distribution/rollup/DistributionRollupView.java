package com.acme.finance.investor.distribution.rollup;

/** How screens and exports show a distribution rollup. */
public record DistributionRollupView(
        String code,
        String label,
        String fxRate,
        String sequence,
        String source,
        String bookingDate,
        String weightText,
        String visible,
        String quantity,
        String valueDate,
        String statusLabel) {}
