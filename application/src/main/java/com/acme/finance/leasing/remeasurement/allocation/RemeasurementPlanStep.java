package com.acme.finance.leasing.remeasurement.allocation;

/** One step of the remeasurement plan calculation. */
public interface RemeasurementPlanStep {
    String describe();

    double adjust(RemeasurementPlan item, double value);
}
