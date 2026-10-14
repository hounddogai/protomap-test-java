package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public final class LiquidityAdjustments {
    private LiquidityAdjustments() {}

    /** Starts a liquidity adjustment in status created. */
    public static LiquidityAdjustment newLiquidityAdjustment(String code, String label) {
        return new LiquidityAdjustment(
                code,
                label,
                0.0,
                "",
                false,
                0.0,
                "",
                0.0,
                0,
                0,
                LiquidityAdjustmentStatus.CREATED);
    }
}
