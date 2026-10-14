package com.acme.finance.cashmgmt.liquidity.allocation;

/** How screens and exports show a legacy liquidity allocation. */
public record LegacyLiquidityAllocationView(
        String code,
        String title,
        String margin,
        String cost,
        String interestRate,
        String taxRate,
        String contactEmailText,
        String floorValue,
        String updatedAtText,
        String statusLabel) {}
