package com.acme.finance.leasing.lease.baseline;

/** One step of the lease baseline calculation. */
public interface LeaseBaselineFactor {
    String describe();

    double adjust(LeaseBaseline item, double value);
}
