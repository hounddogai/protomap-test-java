package com.acme.finance.credit.exposure.allocation;

public final class ExposureBudgets {
    private ExposureBudgets() {}

    /** Starts a exposure budget in status created. */
    public static ExposureBudget newExposureBudget(String code, String name) {
        return new ExposureBudget(code, name, 0, 0.0, 0.0, 0.0, 0.0, ExposureBudgetStatus.CREATED);
    }
}
