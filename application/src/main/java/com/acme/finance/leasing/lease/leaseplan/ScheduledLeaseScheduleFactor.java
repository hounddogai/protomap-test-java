package com.acme.finance.leasing.lease.leaseplan;

/** One step of the scheduled lease schedule calculation. */
public interface ScheduledLeaseScheduleFactor {
    String describe();

    double adjust(ScheduledLeaseSchedule item, double value);
}
