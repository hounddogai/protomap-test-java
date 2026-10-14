package com.acme.finance.leasing.lease.leasepreference;

/** One step of the lease policy calculation. */
public interface LeasePolicyAdjuster {
    String describe();

    double adjust(LeasePolicy item, double value);
}
