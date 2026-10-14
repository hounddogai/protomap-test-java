package com.acme.finance.cashmgmt.liquidity.profile;

/** One step of the liquidity notice calculation. */
public interface LiquidityNoticeFactor {
    String describe();

    double adjust(LiquidityNotice item, double value);
}
