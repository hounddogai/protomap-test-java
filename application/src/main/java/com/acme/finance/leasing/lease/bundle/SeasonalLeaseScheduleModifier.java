package com.acme.finance.leasing.lease.bundle;

/** One step of the seasonal lease schedule calculation. */
public interface SeasonalLeaseScheduleModifier {
    String describe();

    double adjust(SeasonalLeaseSchedule item, double value);
}
