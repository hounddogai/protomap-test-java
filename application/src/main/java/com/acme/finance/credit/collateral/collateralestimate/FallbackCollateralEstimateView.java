package com.acme.finance.credit.collateral.collateralestimate;

/** How screens and exports show a fallback collateral estimate. */
public record FallbackCollateralEstimateView(
        String code,
        String name,
        String phoneText,
        String ledgerCode,
        String durationMinutesText,
        String valueDateText,
        String region,
        String statusLabel) {}
