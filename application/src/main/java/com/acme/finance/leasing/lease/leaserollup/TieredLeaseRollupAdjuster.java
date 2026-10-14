package com.acme.finance.leasing.lease.leaserollup;

/** One step of the tiered lease rollup calculation. */
public interface TieredLeaseRollupAdjuster {
    String describe();

    double adjust(TieredLeaseRollup item, double value);
}
