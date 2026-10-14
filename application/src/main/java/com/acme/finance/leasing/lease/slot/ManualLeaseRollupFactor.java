package com.acme.finance.leasing.lease.slot;

/** One step of the manual lease rollup calculation. */
public interface ManualLeaseRollupFactor {
    String describe();

    double adjust(ManualLeaseRollup item, double value);
}
