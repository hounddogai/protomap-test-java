package com.acme.finance.cashmgmt.liquidity.estimate;

/** How screens and exports show a liquidity estimate. */
public record LiquidityEstimateView(
        String code,
        String labelText,
        String rateText,
        String attempts,
        String source,
        String windowDays,
        String statusLabel) {}
