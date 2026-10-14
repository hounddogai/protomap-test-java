package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

/** How screens and exports show a seasonal liquidity request. */
public record SeasonalLiquidityRequestView(
        String code,
        String title,
        String description,
        String updatedAt,
        String threshold,
        String approvalLimit,
        String expiresAt,
        String category,
        String externalRefText,
        String discount,
        String summary,
        String statusLabel) {}
