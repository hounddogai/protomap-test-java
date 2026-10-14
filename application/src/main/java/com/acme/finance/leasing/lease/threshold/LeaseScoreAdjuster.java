package com.acme.finance.leasing.lease.threshold;

/** One step of the lease score calculation. */
public interface LeaseScoreAdjuster {
    String describe();

    double adjust(LeaseScore item, double value);
}
