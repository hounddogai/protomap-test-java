package com.acme.finance.cashmgmt.liquidity.profile;

/** One step of the liquidity exception calculation. */
public interface LiquidityExceptionFactor {
    String describe();

    double adjust(LiquidityException item, double value);
}
