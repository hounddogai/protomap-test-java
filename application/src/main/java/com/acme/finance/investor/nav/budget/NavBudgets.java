package com.acme.finance.investor.nav.budget;

public final class NavBudgets {
    private NavBudgets() {}

    /** Starts a nav budget in status idle. */
    public static NavBudget newNavBudget(String code, String title) {
        return new NavBudget(code, title, 0.0, 0, "", 0, 0, 0.0, 0, 0.0, NavBudgetStatus.IDLE);
    }
}
