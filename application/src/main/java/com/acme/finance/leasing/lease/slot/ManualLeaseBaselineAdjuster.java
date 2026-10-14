package com.acme.finance.leasing.lease.slot;

/** One step of the manual lease baseline calculation. */
public interface ManualLeaseBaselineAdjuster {
    String describe();

    double adjust(ManualLeaseBaseline item, double value);
}
