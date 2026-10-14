package com.acme.finance.cashmgmt.liquidity.request;

public final class LiquidityMetrics {
    private LiquidityMetrics() {}

    /** Starts a liquidity metric in status created. */
    public static LiquidityMetric newLiquidityMetric(String code, String name) {
        return new LiquidityMetric(code, name, 0.0, "", "", "", 0, "", 0, 0, 0, LiquidityMetricStatus.CREATED);
    }
}
