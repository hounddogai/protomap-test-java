package com.acme.finance.cashmgmt.liquidity.variance;

/** How screens and exports show a default liquidity rollup. */
public record DefaultLiquidityRollupView(
        String codeText,
        String titleText,
        String ceiling,
        String sequence,
        String durationMinutesText,
        String unit,
        String cost,
        String batchSize,
        String updatedAt,
        String statusLabel) {}
