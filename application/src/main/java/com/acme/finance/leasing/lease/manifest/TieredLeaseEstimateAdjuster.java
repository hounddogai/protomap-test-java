package com.acme.finance.leasing.lease.manifest;

/** One step of the tiered lease estimate calculation. */
public interface TieredLeaseEstimateAdjuster {
    String describe();

    double adjust(TieredLeaseEstimate item, double value);
}
