package com.acme.finance.cashmgmt.liquidity.milestone;

/** How screens and exports show a liquidity checkpoint. */
public record LiquidityCheckpointView(
        String code,
        String label,
        String tenorDays,
        String priority,
        String currencyText,
        String capacityText,
        String graceDays,
        String approvalLimit,
        String statusLabel) {}
