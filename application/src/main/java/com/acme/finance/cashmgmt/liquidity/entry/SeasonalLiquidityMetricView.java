package com.acme.finance.cashmgmt.liquidity.entry;

/** How screens and exports show a seasonal liquidity metric. */
public record SeasonalLiquidityMetricView(
        String code,
        String name,
        String category,
        String principal,
        String tenorDays,
        String updatedAt,
        String threshold,
        String weightText,
        String statusLabel) {}
