package com.acme.finance.cashmgmt.liquidity.profile;

/** One step of the liquidity profile calculation. */
public interface LiquidityProfileStep {
    String describe();

    double adjust(LiquidityProfile item, double value);
}
