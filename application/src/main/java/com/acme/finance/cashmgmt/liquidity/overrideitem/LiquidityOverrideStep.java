package com.acme.finance.cashmgmt.liquidity.overrideitem;

/** One step of the liquidity override calculation. */
public interface LiquidityOverrideStep {
    String describe();

    double adjust(LiquidityOverride item, double value);
}
