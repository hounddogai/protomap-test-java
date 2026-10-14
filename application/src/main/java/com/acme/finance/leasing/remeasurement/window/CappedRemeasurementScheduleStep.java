package com.acme.finance.leasing.remeasurement.window;

/** One step of the capped remeasurement schedule calculation. */
public interface CappedRemeasurementScheduleStep {
    String describe();

    double adjust(CappedRemeasurementSchedule item, double value);
}
