package com.acme.finance.fpna.driver.forecast;

/** One step of the strict driver tier calculation. */
public interface StrictDriverTierFactor {
    String describe();

    double adjust(StrictDriverTier item, double value);
}
