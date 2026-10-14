package com.acme.finance.cashmgmt.liquidity.estimate;

public final class LiquidityVariances {
    private LiquidityVariances() {}

    /** Starts a liquidity variance in status requested. */
    public static LiquidityVariance newLiquidityVariance(String code, String title) {
        return new LiquidityVariance(code, title, "", 0, "", 0, LiquidityVarianceStatus.REQUESTED);
    }
}
