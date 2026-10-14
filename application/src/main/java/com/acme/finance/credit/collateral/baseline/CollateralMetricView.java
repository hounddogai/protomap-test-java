package com.acme.finance.credit.collateral.baseline;

/** How screens and exports show a collateral metric. */
public record CollateralMetricView(
        String code,
        String labelText,
        String pinned,
        String source,
        String region,
        String version,
        String summary,
        String counterparty,
        String expiresAt,
        String entityCodeText,
        String statusLabel) {}
