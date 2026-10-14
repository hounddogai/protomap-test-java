package com.acme.finance.credit.collateral.collateralthreshold;

/** How screens and exports show a fallback collateral threshold. */
public record FallbackCollateralThresholdView(
        String code,
        String labelText,
        String timezone,
        String retries,
        String maximum,
        String revision,
        String amount,
        String statusLabel) {}
