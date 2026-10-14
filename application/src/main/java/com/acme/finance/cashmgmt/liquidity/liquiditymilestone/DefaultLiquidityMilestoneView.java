package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** How screens and exports show a default liquidity milestone. */
public record DefaultLiquidityMilestoneView(
        String code,
        String name,
        String createdAtText,
        String startsAt,
        String cost,
        String bookingDate,
        String principalText,
        String threshold,
        String budget,
        String descriptionText,
        String statusLabel) {}
