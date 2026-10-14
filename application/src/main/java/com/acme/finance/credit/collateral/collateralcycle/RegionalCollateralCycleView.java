package com.acme.finance.credit.collateral.collateralcycle;

/** How screens and exports show a regional collateral cycle. */
public record RegionalCollateralCycleView(
        String codeText,
        String label,
        String invoiceRef,
        String weight,
        String maximum,
        String checksum,
        String versionText,
        String visible,
        String pinnedText,
        String updatedAt,
        String statusLabel) {}
