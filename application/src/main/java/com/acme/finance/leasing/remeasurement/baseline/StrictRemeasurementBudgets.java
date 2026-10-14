package com.acme.finance.leasing.remeasurement.baseline;

public final class StrictRemeasurementBudgets {
    private StrictRemeasurementBudgets() {}

    /** Starts a strict remeasurement budget in status new. */
    public static StrictRemeasurementBudget newStrictRemeasurementBudget(String code, String name) {
        return new StrictRemeasurementBudget(code, name, 0.0, "", 0.0, 0, StrictRemeasurementBudgetStatus.NEW);
    }
}
