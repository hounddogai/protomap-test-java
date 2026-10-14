package com.acme.finance.leasing.lease.leaserollup;

/** One step of the lease cycle calculation. */
public interface LeaseCycleModifier {
    String describe();

    double adjust(LeaseCycle item, double value);
}
