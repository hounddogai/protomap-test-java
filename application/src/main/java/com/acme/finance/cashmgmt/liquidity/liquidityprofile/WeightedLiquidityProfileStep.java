package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

/** One step of the weighted liquidity profile calculation. */
public interface WeightedLiquidityProfileStep {
    String describe();

    double adjust(WeightedLiquidityProfile item, double value);
}
