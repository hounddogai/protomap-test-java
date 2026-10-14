package com.acme.finance.leasing.remeasurement.mapping;

/** One step of the lenient remeasurement rollup calculation. */
public interface LenientRemeasurementRollupModifier {
    String describe();

    double adjust(LenientRemeasurementRollup item, double value);
}
