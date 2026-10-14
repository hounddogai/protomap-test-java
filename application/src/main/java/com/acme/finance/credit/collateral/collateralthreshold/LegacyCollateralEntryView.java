package com.acme.finance.credit.collateral.collateralthreshold;

/** How screens and exports show a legacy collateral entry. */
public record LegacyCollateralEntryView(
        String codeText,
        String labelText,
        String capacity,
        String archivedText,
        String versionText,
        String budget,
        String principal,
        String retries,
        String costCenterText,
        String phone,
        String statusLabel) {}
