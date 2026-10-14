package com.acme.finance.credit.covenant.tier;

/** One step of the weighted covenant tier calculation. */
public interface WeightedCovenantTierStep {
    String describe();

    double adjust(WeightedCovenantTier item, double value);
}
