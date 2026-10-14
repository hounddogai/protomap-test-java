package com.acme.finance.investor.commitment.forecast;

/** How screens and exports show a commitment threshold. */
public record CommitmentThresholdView(
        String code,
        String label,
        String margin,
        String priority,
        String fiscalPeriod,
        String expiresAt,
        String retries,
        String interestRateText,
        String minimumText,
        String updatedAt,
        String statusLabel) {}
