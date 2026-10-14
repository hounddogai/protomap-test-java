package com.acme.finance.cashmgmt.liquidity.estimate;

/** One step of the liquidity variance calculation. */
public interface LiquidityVarianceAdjuster {
    String describe();

    double adjust(LiquidityVariance item, double value);
}
