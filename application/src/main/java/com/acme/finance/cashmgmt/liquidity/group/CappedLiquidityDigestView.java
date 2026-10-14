package com.acme.finance.cashmgmt.liquidity.group;

/** How screens and exports show a capped liquidity digest. */
public record CappedLiquidityDigestView(
        String code,
        String title,
        String glAccountText,
        String quantity,
        String endsAt,
        String timezone,
        String summary,
        String floorValueText,
        String margin,
        String expiresAt,
        String statusLabel) {}
