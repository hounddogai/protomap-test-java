package com.acme.finance.credit.collateral.assignment;

/** How screens and exports show a collateral mapping. */
public record CollateralMappingView(
        String code,
        String label,
        String expiresAt,
        String unit,
        String pinnedText,
        String statusLabel) {}
