package com.acme.finance.leasing.remeasurement.rule;

/** One step of the scheduled remeasurement override calculation. */
public interface ScheduledRemeasurementOverrideAdjuster {
    String describe();

    double adjust(ScheduledRemeasurementOverride item, double value);
}
