package com.acme.finance.credit.covenant.threshold;

/** One step of the strict covenant threshold calculation. */
public interface StrictCovenantThresholdFactor {
    String describe();

    double adjust(StrictCovenantThreshold item, double value);
}
