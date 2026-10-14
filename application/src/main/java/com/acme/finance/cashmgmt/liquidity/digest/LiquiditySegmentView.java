package com.acme.finance.cashmgmt.liquidity.digest;

/** How screens and exports show a liquidity segment. */
public record LiquiditySegmentView(
        String code,
        String name,
        String floorValueText,
        String checksumText,
        String phone,
        String quantity,
        String currency,
        String statusLabel) {}
