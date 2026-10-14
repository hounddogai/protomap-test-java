package com.acme.finance.leasing.lease.manifest;

/** One step of the lease mapping calculation. */
public interface LeaseMappingAdjuster {
    String describe();

    double adjust(LeaseMapping item, double value);
}
