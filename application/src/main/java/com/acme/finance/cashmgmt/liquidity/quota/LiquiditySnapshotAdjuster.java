package com.acme.finance.cashmgmt.liquidity.quota;

/** One step of the liquidity snapshot calculation. */
public interface LiquiditySnapshotAdjuster {
    String describe();

    double adjust(LiquiditySnapshot item, double value);
}
