package com.acme.finance.cashmgmt.liquidity.variance;

public final class CappedLiquidityVariances {
    private CappedLiquidityVariances() {}

    /** Starts a capped liquidity variance in status draft. */
    public static CappedLiquidityVariance newCappedLiquidityVariance(String code, String label) {
        return new CappedLiquidityVariance(code, label, false, 0.0, 0, "", 0, CappedLiquidityVarianceStatus.DRAFT);
    }
}
