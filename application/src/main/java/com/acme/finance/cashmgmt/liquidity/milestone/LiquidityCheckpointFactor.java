package com.acme.finance.cashmgmt.liquidity.milestone;

/** One step of the liquidity checkpoint calculation. */
public interface LiquidityCheckpointFactor {
    String describe();

    double adjust(LiquidityCheckpoint item, double value);
}
