package com.acme.finance.cashmgmt.liquidity.entry;

/** How screens and exports show a seasonal liquidity audit. */
public record SeasonalLiquidityAuditView(
        String code,
        String name,
        String floorValue,
        String timezone,
        String ratioText,
        String approvalLimit,
        String phone,
        String statusLabel) {}
