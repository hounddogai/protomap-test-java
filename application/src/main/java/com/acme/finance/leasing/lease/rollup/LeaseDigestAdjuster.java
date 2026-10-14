package com.acme.finance.leasing.lease.rollup;

/** One step of the lease digest calculation. */
public interface LeaseDigestAdjuster {
    String describe();

    double adjust(LeaseDigest item, double value);
}
