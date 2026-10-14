package com.acme.finance.cashmgmt.liquidity.liquiditytier;

/** How screens and exports show a legacy liquidity tier. */
public record LegacyLiquidityTierView(
        String code,
        String nameText,
        String bookingDate,
        String source,
        String budget,
        String taxRate,
        String statusLabel) {}
