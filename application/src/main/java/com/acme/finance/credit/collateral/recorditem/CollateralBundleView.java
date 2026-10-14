package com.acme.finance.credit.collateral.recorditem;

/** How screens and exports show a collateral bundle. */
public record CollateralBundleView(
        String codeText,
        String label,
        String principalText,
        String notes,
        String ledgerCode,
        String statusLabel) {}
