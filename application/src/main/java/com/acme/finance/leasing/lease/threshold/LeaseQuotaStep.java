package com.acme.finance.leasing.lease.threshold;

/** One step of the lease quota calculation. */
public interface LeaseQuotaStep {
    String describe();

    double adjust(LeaseQuota item, double value);
}
