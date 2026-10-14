package com.acme.finance.cashmgmt.liquidity.variance;

/** One step of the capped liquidity variance calculation. */
public interface CappedLiquidityVarianceStep {
    String describe();

    double adjust(CappedLiquidityVariance item, double value);
}
