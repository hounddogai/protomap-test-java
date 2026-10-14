package com.acme.finance.cashmgmt.liquidity.overrideitem;

/** How screens and exports show a liquidity override. */
public record LiquidityOverrideView(
        String code,
        String title,
        String counterparty,
        String budget,
        String graceDays,
        String statusLabel) {}
