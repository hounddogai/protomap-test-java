package com.acme.finance.leasing.renewal.schedule;

/** One step of the renewal threshold calculation. */
public interface RenewalThresholdFactor {
    String describe();

    double adjust(RenewalThreshold item, double value);
}
