package com.acme.finance.spendctl.spendlimit.budget;

public final class SpendLimitBudgets {
    private SpendLimitBudgets() {}

    /** Starts a spend limit budget in status idle. */
    public static SpendLimitBudget newSpendLimitBudget(String code, String name) {
        return new SpendLimitBudget(code, name, 0.0, 0, 0, 0.0, SpendLimitBudgetStatus.IDLE);
    }
}
