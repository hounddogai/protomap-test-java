package com.acme.finance.cashmgmt.liquidity.estimate;

/** One step of the liquidity estimate calculation. */
public interface LiquidityEstimateFactor {
    String describe();

    double adjust(LiquidityEstimate item, double value);
}
