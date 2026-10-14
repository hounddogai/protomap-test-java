package com.acme.finance.cashmgmt.liquidity.variance;

/** How screens and exports show a default liquidity adjustment. */
public record DefaultLiquidityAdjustmentView(
        String code,
        String title,
        String phone,
        String checksum,
        String attempts,
        String minimum,
        String statusLabel) {}
