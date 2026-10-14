package com.acme.finance.investor.capitalcall.budget;

public final class CapitalCallBudgets {
    private CapitalCallBudgets() {}

    /** Starts a capital call budget in status open. */
    public static CapitalCallBudget newCapitalCallBudget(String code, String name) {
        return new CapitalCallBudget(code, name, "", 0.0, 0, "", CapitalCallBudgetStatus.OPEN);
    }
}
