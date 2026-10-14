package com.acme.finance.credit.collateral.digest;

/** How screens and exports show a collateral digest. */
public record CollateralDigestView(
        String code,
        String title,
        String threshold,
        String updatedAt,
        String valueDate,
        String approvedText,
        String notes,
        String attempts,
        String statusLabel) {}
