package com.acme.finance.leasing.lease.plan;

/** One step of the lease estimate calculation. */
public interface LeaseEstimateFactor {
    String describe();

    double adjust(LeaseEstimate item, double value);
}
