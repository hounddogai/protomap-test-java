package com.acme.finance.leasing.remeasurement.window;

/** One step of the remeasurement window calculation. */
public interface RemeasurementWindowModifier {
    String describe();

    double adjust(RemeasurementWindow item, double value);
}
