package com.acme.finance.cashmgmt.liquidity.quota;

/** How screens and exports show a liquidity snapshot. */
public record LiquiditySnapshotView(
        String codeText,
        String label,
        String valueDateText,
        String principal,
        String fxRateText,
        String unit,
        String costCenter,
        String region,
        String budgetText,
        String statusLabel) {}
