package com.acme.finance.investor.distribution.adjustment;

/** How screens and exports show a distribution bundle. */
public record DistributionBundleView(
        String code,
        String name,
        String rateText,
        String unit,
        String archived,
        String priority,
        String statusLabel) {}
