package com.acme.finance.leasing.lease.plan;

/** One step of the lease schedule calculation. */
public interface LeaseScheduleAdjuster {
    String describe();

    double adjust(LeaseSchedule item, double value);
}
