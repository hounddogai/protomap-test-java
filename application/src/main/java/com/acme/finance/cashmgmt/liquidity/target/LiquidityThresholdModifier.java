package com.acme.finance.cashmgmt.liquidity.target;

/** One step of the liquidity threshold calculation. */
public interface LiquidityThresholdModifier {
    String describe();

    double adjust(LiquidityThreshold item, double value);
}
