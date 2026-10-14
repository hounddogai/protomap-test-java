package com.acme.finance.leasing.lease.bundle;

/** One step of the lease record calculation. */
public interface LeaseRecordStep {
    String describe();

    double adjust(LeaseRecord item, double value);
}
