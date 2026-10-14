package com.acme.finance.cashmgmt.liquidity.quota;

/** How screens and exports show a tiered liquidity score. */
public record TieredLiquidityScoreView(
        String code,
        String title,
        String fiscalPeriod,
        String durationMinutes,
        String capacity,
        String batchSizeText,
        String createdAt,
        String approvalLimit,
        String exposure,
        String limit,
        String statusLabel) {}
