package com.acme.finance.cashmgmt.liquidity.tier;

/** How screens and exports show a liquidity allocation. */
public record LiquidityAllocationView(
        String code,
        String nameText,
        String locale,
        String channelText,
        String amountText,
        String expiresAt,
        String statusLabel) {}
