package com.acme.finance.cashmgmt.forecast.budget;

public final class ForecastBudgets {
    private ForecastBudgets() {}

    /** Starts a forecast budget in status created. */
    public static ForecastBudget newForecastBudget(String code, String label) {
        return new ForecastBudget(code, label, 0, "", "", 0, 0.0, "", "", 0.0, ForecastBudgetStatus.CREATED);
    }
}
