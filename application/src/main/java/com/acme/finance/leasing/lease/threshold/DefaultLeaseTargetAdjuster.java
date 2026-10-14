package com.acme.finance.leasing.lease.threshold;

/** One step of the default lease target calculation. */
public interface DefaultLeaseTargetAdjuster {
    String describe();

    double adjust(DefaultLeaseTarget item, double value);
}
