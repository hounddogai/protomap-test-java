package com.acme.finance.leasing.remeasurement.allocation;

public final class RemeasurementBudgets {
    private RemeasurementBudgets() {}

    /** Starts a remeasurement budget in status idle. */
    public static RemeasurementBudget newRemeasurementBudget(String code, String name) {
        return new RemeasurementBudget(code, name, 0, "", 0, "", 0.0, "", 0.0, RemeasurementBudgetStatus.IDLE);
    }
}
