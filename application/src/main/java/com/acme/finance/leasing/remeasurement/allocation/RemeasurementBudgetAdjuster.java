package com.acme.finance.leasing.remeasurement.allocation;

/** One step of the remeasurement budget calculation. */
public interface RemeasurementBudgetAdjuster {
    String describe();

    double adjust(RemeasurementBudget item, double value);
}
