package com.acme.finance.investor.nav.batch;

public final class ManualNavBudgets {
    private ManualNavBudgets() {}

    /** Starts a manual nav budget in status new. */
    public static ManualNavBudget newManualNavBudget(String code, String name) {
        return new ManualNavBudget(code, name, 0.0, 0, 0, 0.0, ManualNavBudgetStatus.NEW);
    }
}
