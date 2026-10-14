package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** How screens and exports show a liquidity summary. */
public record LiquiditySummaryView(
        String code,
        String titleText,
        String revision,
        String version,
        String ceiling,
        String amountText,
        String interestRateText,
        String externalRef,
        String country,
        String approvalLimit,
        String statusLabel) {}
