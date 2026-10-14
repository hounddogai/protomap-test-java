package com.acme.finance.leasing.remeasurement.rule;

/** One step of the remeasurement rule calculation. */
public interface RemeasurementRuleFactor {
    String describe();

    double adjust(RemeasurementRule item, double value);
}
