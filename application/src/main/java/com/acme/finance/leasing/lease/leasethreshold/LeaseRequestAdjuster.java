package com.acme.finance.leasing.lease.leasethreshold;

/** One step of the lease request calculation. */
public interface LeaseRequestAdjuster {
    String describe();

    double adjust(LeaseRequest item, double value);
}
