package com.acme.finance.leasing.remeasurement.rollup;

/** One step of the remeasurement preference calculation. */
public interface RemeasurementPreferenceStep {
    String describe();

    double adjust(RemeasurementPreference item, double value);
}
