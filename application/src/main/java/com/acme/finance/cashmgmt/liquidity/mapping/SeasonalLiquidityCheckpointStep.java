package com.acme.finance.cashmgmt.liquidity.mapping;

/** One step of the seasonal liquidity checkpoint calculation. */
public interface SeasonalLiquidityCheckpointStep {
    String describe();

    double adjust(SeasonalLiquidityCheckpoint item, double value);
}
