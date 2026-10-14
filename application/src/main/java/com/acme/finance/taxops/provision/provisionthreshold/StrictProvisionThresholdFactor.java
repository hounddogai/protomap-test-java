package com.acme.finance.taxops.provision.provisionthreshold;

/** One step of the strict provision threshold calculation. */
public interface StrictProvisionThresholdFactor {
    String describe();

    double adjust(StrictProvisionThreshold item, double value);
}
