package com.acme.finance.closeops.periodclose.budget;

public final class PeriodCloseBudgets {
    private PeriodCloseBudgets() {}

    /** Starts a period close budget in status open. */
    public static PeriodCloseBudget newPeriodCloseBudget(String code, String name) {
        return new PeriodCloseBudget(code, name, "", "", "", 0, PeriodCloseBudgetStatus.OPEN);
    }
}
