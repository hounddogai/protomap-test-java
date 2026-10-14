package com.acme.finance.cashmgmt.liquidity.milestone;

/** How screens and exports show a liquidity milestone. */
public record LiquidityMilestoneView(
        String codeText,
        String title,
        String localeText,
        String category,
        String updatedAtText,
        String rateText,
        String amountText,
        String ceilingText,
        String batchSize,
        String phoneText,
        String statusLabel) {}
