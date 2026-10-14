package com.acme.finance.leasing.remeasurement.rollup;

/** One step of the remeasurement schedule calculation. */
public interface RemeasurementScheduleModifier {
    String describe();

    double adjust(RemeasurementSchedule item, double value);
}
