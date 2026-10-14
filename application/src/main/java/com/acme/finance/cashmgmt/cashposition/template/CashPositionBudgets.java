package com.acme.finance.cashmgmt.cashposition.template;

public final class CashPositionBudgets {
    private CashPositionBudgets() {}

    /** Starts a cash position budget in status requested. */
    public static CashPositionBudget newCashPositionBudget(String code, String name) {
        return new CashPositionBudget(code, name, "", false, 0, 0, 0.0, CashPositionBudgetStatus.REQUESTED);
    }
}
