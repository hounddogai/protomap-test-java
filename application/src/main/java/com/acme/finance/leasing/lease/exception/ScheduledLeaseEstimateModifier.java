package com.acme.finance.leasing.lease.exception;

/** One step of the scheduled lease estimate calculation. */
public interface ScheduledLeaseEstimateModifier {
    String describe();

    double adjust(ScheduledLeaseEstimate item, double value);
}
