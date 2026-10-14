package com.acme.finance.fpna.driver.summary;

/** One step of the primary driver schedule calculation. */
public interface PrimaryDriverScheduleAdjuster {
    String describe();

    double adjust(PrimaryDriverSchedule item, double value);
}
