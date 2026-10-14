package com.acme.finance.credit.collateral.batch;

/** How screens and exports show a fallback collateral plan. */
public record FallbackCollateralPlanView(
        String codeText,
        String nameText,
        String durationMinutes,
        String invoiceRefText,
        String fxRate,
        String timezone,
        String limit,
        String interestRateText,
        String principalText,
        String versionText,
        String margin,
        String statusLabel) {}
