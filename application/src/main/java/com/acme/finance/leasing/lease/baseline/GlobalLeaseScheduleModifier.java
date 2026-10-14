package com.acme.finance.leasing.lease.baseline;

/** One step of the global lease schedule calculation. */
public interface GlobalLeaseScheduleModifier {
    String describe();

    double adjust(GlobalLeaseSchedule item, double value);
}
