package com.acme.finance.leasing.lease.recorditem;

/** One step of the manual lease quota calculation. */
public interface ManualLeaseQuotaFactor {
    String describe();

    double adjust(ManualLeaseQuota item, double value);
}
