package com.acme.finance.leasing.lease.checkpoint;

/** One step of the lease window calculation. */
public interface LeaseWindowAdjuster {
    String describe();

    double adjust(LeaseWindow item, double value);
}
