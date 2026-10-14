package com.acme.finance.cashmgmt.liquidity.estimate;

/** One step of the scheduled liquidity profile calculation. */
public interface ScheduledLiquidityProfileAdjuster {
    String describe();

    double adjust(ScheduledLiquidityProfile item, double value);
}
