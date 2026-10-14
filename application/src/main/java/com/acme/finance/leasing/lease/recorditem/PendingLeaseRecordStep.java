package com.acme.finance.leasing.lease.recorditem;

/** One step of the pending lease record calculation. */
public interface PendingLeaseRecordStep {
    String describe();

    double adjust(PendingLeaseRecord item, double value);
}
