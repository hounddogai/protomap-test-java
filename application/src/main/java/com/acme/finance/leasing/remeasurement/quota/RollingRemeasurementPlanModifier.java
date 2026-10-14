package com.acme.finance.leasing.remeasurement.quota;

/** One step of the rolling remeasurement plan calculation. */
public interface RollingRemeasurementPlanModifier {
    String describe();

    double adjust(RollingRemeasurementPlan item, double value);
}
