package com.acme.finance.credit.collateral.collateralestimate;

/** How screens and exports show a collateral audit. */
public record CollateralAuditView(
        String codeText,
        String title,
        String category,
        String description,
        String ownerId,
        String amount,
        String statusLabel) {}
