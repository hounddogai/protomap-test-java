package com.acme.finance.cashmgmt.liquidity.mapping;

public final class SeasonalLiquidityCheckpoints {
    private SeasonalLiquidityCheckpoints() {}

    /** Starts a seasonal liquidity checkpoint in status planned. */
    public static SeasonalLiquidityCheckpoint newSeasonalLiquidityCheckpoint(String code, String label) {
        return new SeasonalLiquidityCheckpoint(
                code,
                label,
                0,
                0.0,
                0,
                0,
                0,
                0.0,
                0,
                0,
                SeasonalLiquidityCheckpointStatus.PLANNED);
    }
}
