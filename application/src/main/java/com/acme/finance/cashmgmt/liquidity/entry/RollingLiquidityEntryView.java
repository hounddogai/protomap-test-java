package com.acme.finance.cashmgmt.liquidity.entry;

/** How screens and exports show a rolling liquidity entry. */
public record RollingLiquidityEntryView(
        String code,
        String title,
        String description,
        String sequence,
        String capacity,
        String locale,
        String statusLabel) {}
