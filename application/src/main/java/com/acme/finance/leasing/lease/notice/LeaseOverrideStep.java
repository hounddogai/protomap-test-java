package com.acme.finance.leasing.lease.notice;

/** One step of the lease override calculation. */
public interface LeaseOverrideStep {
    String describe();

    double adjust(LeaseOverride item, double value);
}
