package com.acme.finance.cashmgmt.liquidity.liquiditytier;

/** How screens and exports show a manual liquidity schedule. */
public record ManualLiquidityScheduleView(
        String code,
        String titleText,
        String ceilingText,
        String retries,
        String tenorDays,
        String timezone,
        String windowDaysText,
        String statusLabel) {}
