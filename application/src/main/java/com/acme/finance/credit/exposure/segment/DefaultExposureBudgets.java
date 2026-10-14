package com.acme.finance.credit.exposure.segment;

public final class DefaultExposureBudgets {
    private DefaultExposureBudgets() {}

    /** Starts a default exposure budget in status created. */
    public static DefaultExposureBudget newDefaultExposureBudget(String code, String name) {
        return new DefaultExposureBudget(code, name, 0.0, "", 0, 0, 0.0, DefaultExposureBudgetStatus.CREATED);
    }
}
