package com.acme.finance.credit.collateral.estimate;

/** How screens and exports show a collateral estimate. */
public record CollateralEstimateView(
        String code,
        String name,
        String approvedText,
        String timezone,
        String amountText,
        String currency,
        String maximum,
        String archivedText,
        String sequence,
        String statusLabel) {}
