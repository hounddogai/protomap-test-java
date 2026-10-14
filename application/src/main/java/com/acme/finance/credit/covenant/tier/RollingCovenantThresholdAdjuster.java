package com.acme.finance.credit.covenant.tier;

/** One step of the rolling covenant threshold calculation. */
public interface RollingCovenantThresholdAdjuster {
    String describe();

    double adjust(RollingCovenantThreshold item, double value);
}
