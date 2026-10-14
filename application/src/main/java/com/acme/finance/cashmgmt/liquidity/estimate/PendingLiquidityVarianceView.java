package com.acme.finance.cashmgmt.liquidity.estimate;

/** How screens and exports show a pending liquidity variance. */
public record PendingLiquidityVarianceView(
        String codeText,
        String labelText,
        String maximum,
        String visible,
        String weight,
        String statusLabel) {}
