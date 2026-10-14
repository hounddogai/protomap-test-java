package com.acme.finance.cashmgmt.liquidity.quota;

/** How screens and exports show a liquidity entry. */
public record LiquidityEntryView(
        String code,
        String title,
        String weight,
        String currency,
        String endsAt,
        String statusLabel) {}
