package com.acme.finance.leasing.remeasurement.template;

/** One step of the lenient remeasurement window calculation. */
public interface LenientRemeasurementWindowFactor {
    String describe();

    double adjust(LenientRemeasurementWindow item, double value);
}
