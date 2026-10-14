package com.acme.finance.cashmgmt.liquidity.profile;

/** How screens and exports show a liquidity profile. */
public record LiquidityProfileView(
        String code,
        String title,
        String fiscalPeriodText,
        String endsAt,
        String revision,
        String glAccount,
        String approved,
        String exposure,
        String ceiling,
        String weight,
        String statusLabel) {}
