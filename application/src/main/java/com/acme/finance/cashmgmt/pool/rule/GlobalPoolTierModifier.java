package com.acme.finance.cashmgmt.pool.rule;

/** One step of the global pool tier calculation. */
public interface GlobalPoolTierModifier {
    String describe();

    double adjust(GlobalPoolTier item, double value);
}
