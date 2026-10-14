package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.HashMap;

public final class PendingLiquidityVariances {
    private PendingLiquidityVariances() {}

    /** Starts a pending liquidity variance in status new. */
    public static PendingLiquidityVariance newPendingLiquidityVariance(String code, String label) {
        return new PendingLiquidityVariance(
                code,
                label,
                0.0,
                false,
                0.0,
                new HashMap<>(),
                PendingLiquidityVarianceStatus.NEW);
    }
}
