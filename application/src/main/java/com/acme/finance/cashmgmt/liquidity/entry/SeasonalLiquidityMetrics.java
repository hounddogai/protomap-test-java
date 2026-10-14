package com.acme.finance.cashmgmt.liquidity.entry;

public final class SeasonalLiquidityMetrics {
    private SeasonalLiquidityMetrics() {}

    /** Starts a seasonal liquidity metric in status created. */
    public static SeasonalLiquidityMetric newSeasonalLiquidityMetric(String code, String name) {
        return new SeasonalLiquidityMetric(code, name, "", 0.0, 0, 0, 0.0, 0.0, SeasonalLiquidityMetricStatus.CREATED);
    }
}
