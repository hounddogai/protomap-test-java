package com.acme.finance.investor.distribution.claim;

/** How screens and exports show a distribution claim. */
public record DistributionClaimView(
        String code,
        String name,
        String budget,
        String quantity,
        String fxRate,
        String scoreText,
        String batchSize,
        String phone,
        String statusLabel) {}
