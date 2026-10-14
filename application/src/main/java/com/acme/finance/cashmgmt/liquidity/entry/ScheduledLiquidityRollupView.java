package com.acme.finance.cashmgmt.liquidity.entry;

/** How screens and exports show a scheduled liquidity rollup. */
public record ScheduledLiquidityRollupView(
        String code,
        String label,
        String priority,
        String tenorDaysText,
        String country,
        String principal,
        String archivedText,
        String rate,
        String batchSizeText,
        String statusLabel) {}
