package com.acme.finance.fpna.variance.baseline;

/** How screens and exports show a batched variance profile. */
public record BatchedVarianceProfileView(
        String codeText,
        String titleText,
        String phoneText,
        String ownerIdText,
        String capacity,
        String threshold,
        String fiscalPeriodText,
        String expiresAt,
        String regionText,
        String statusLabel) {}
