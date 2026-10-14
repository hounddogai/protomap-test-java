package com.acme.finance.closeops.accrual.manifest;

/** One step of the accrual schedule calculation. */
public interface AccrualScheduleAdjuster {
    String describe();

    double adjust(AccrualSchedule item, double value);
}
