package com.acme.finance.leasing.remeasurement.mapping;

/** One step of the rolling remeasurement mapping calculation. */
public interface RollingRemeasurementMappingAdjuster {
    String describe();

    double adjust(RollingRemeasurementMapping item, double value);
}
