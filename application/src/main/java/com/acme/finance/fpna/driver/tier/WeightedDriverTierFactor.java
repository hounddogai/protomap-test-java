package com.acme.finance.fpna.driver.tier;

/** One step of the weighted driver tier calculation. */
public interface WeightedDriverTierFactor {
    String describe();

    double adjust(WeightedDriverTier item, double value);
}
