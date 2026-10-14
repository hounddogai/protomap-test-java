package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public final class ManualLiquidityMetrics {
    private ManualLiquidityMetrics() {}

    /** Starts a manual liquidity metric in status planned. */
    public static ManualLiquidityMetric newManualLiquidityMetric(String code, String name) {
        return new ManualLiquidityMetric(code, name, 0, 0, "", "", "", 0.0, "", ManualLiquidityMetricStatus.PLANNED);
    }
}
