package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.HashMap;

public final class LiquidityEstimates {
    private LiquidityEstimates() {}

    /** Starts a liquidity estimate in status created. */
    public static LiquidityEstimate newLiquidityEstimate(String code, String label) {
        return new LiquidityEstimate(code, label, 0.0, new HashMap<>(), 0, "", 0, LiquidityEstimateStatus.CREATED);
    }
}
