package com.acme.finance.leasing.lease.threshold;

/** One step of the lease threshold calculation. */
public interface LeaseThresholdStep {
    String describe();

    double adjust(LeaseThreshold item, double value);
}
