package com.acme.finance.credit.collateral.batch;

/** How screens and exports show a rolling collateral batch. */
public record RollingCollateralBatchView(
        String codeText,
        String label,
        String contactEmailText,
        String endsAt,
        String maximumText,
        String version,
        String interestRateText,
        String localeText,
        String createdAt,
        String statusLabel) {}
