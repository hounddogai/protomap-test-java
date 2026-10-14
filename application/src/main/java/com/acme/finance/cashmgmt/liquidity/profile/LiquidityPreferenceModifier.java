package com.acme.finance.cashmgmt.liquidity.profile;

/** One step of the liquidity preference calculation. */
public interface LiquidityPreferenceModifier {
    String describe();

    double adjust(LiquidityPreference item, double value);
}
