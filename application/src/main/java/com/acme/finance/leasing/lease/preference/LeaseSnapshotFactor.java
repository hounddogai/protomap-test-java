package com.acme.finance.leasing.lease.preference;

/** One step of the lease snapshot calculation. */
public interface LeaseSnapshotFactor {
    String describe();

    double adjust(LeaseSnapshot item, double value);
}
