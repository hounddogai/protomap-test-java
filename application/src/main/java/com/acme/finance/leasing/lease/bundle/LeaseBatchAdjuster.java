package com.acme.finance.leasing.lease.bundle;

/** One step of the lease batch calculation. */
public interface LeaseBatchAdjuster {
    String describe();

    double adjust(LeaseBatch item, double value);
}
