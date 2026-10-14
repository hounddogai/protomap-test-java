package com.acme.finance.cashmgmt.liquidity.group;

public final class LegacyLiquidityThresholds {
    private LegacyLiquidityThresholds() {}

    /** Starts a legacy liquidity threshold in status open. */
    public static LegacyLiquidityThreshold newLegacyLiquidityThreshold(String code, String label) {
        return new LegacyLiquidityThreshold(code, label, 0.0, 0, 0, 0.0, false, LegacyLiquidityThresholdStatus.OPEN);
    }
}
