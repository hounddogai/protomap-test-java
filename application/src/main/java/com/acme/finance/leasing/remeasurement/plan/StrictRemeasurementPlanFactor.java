package com.acme.finance.leasing.remeasurement.plan;

/** One step of the strict remeasurement plan calculation. */
public interface StrictRemeasurementPlanFactor {
    String describe();

    double adjust(StrictRemeasurementPlan item, double value);
}
