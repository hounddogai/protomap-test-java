package com.acme.finance.credit.collateral.policy;

/** How screens and exports show a tiered collateral baseline. */
public record TieredCollateralBaselineView(
        String code,
        String labelText,
        String ownerId,
        String externalRefText,
        String amountText,
        String glAccount,
        String reviewer,
        String margin,
        String channelText,
        String capacity,
        String statusLabel) {}
