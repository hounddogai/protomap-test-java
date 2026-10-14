package com.acme.finance.investor.distribution.threshold;

/** How screens and exports show a distribution threshold. */
public record DistributionThresholdView(
        String code,
        String title,
        String floorValueText,
        String updatedAt,
        String entityCodeText,
        String weight,
        String currency,
        String budget,
        String name,
        String statusLabel) {}
