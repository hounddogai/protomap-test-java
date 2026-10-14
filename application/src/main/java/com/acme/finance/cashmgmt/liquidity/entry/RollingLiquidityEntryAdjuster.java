package com.acme.finance.cashmgmt.liquidity.entry;

/** One step of the rolling liquidity entry calculation. */
public interface RollingLiquidityEntryAdjuster {
    String describe();

    double adjust(RollingLiquidityEntry item, double value);
}
