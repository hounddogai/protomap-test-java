package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

/** How screens and exports show a liquidity rule. */
public record LiquidityRuleView(
        String code,
        String labelText,
        String quantity,
        String source,
        String reviewer,
        String statusLabel) {}
