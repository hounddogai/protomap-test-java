package com.acme.finance.cashmgmt.liquidity.target;

/** How screens and exports show a liquidity score. */
public record LiquidityScoreView(
        String code,
        String name,
        String ownerIdText,
        String title,
        String sequence,
        String attempts,
        String statusLabel) {}
