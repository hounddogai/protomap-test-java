package com.acme.finance.credit.covenant.cycle;

/** One step of the covenant threshold calculation. */
public interface CovenantThresholdFactor {
    String describe();

    double adjust(CovenantThreshold item, double value);
}
