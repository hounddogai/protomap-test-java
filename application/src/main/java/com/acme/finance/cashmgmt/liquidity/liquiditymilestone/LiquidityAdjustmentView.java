package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** How screens and exports show a liquidity adjustment. */
public record LiquidityAdjustmentView(
        String codeText,
        String label,
        String taxRateText,
        String titleText,
        String approved,
        String principal,
        String descriptionText,
        String floorValue,
        String bookingDate,
        String retries,
        String statusLabel) {}
