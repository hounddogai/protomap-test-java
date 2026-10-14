package com.acme.finance.cashmgmt.liquidity.variance;

public final class DefaultLiquidityAdjustments {
    private DefaultLiquidityAdjustments() {}

    /** Starts a default liquidity adjustment in status draft. */
    public static DefaultLiquidityAdjustment newDefaultLiquidityAdjustment(String code, String title) {
        return new DefaultLiquidityAdjustment(code, title, "", "", 0, 0.0, DefaultLiquidityAdjustmentStatus.DRAFT);
    }
}
