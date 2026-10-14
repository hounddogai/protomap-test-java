package com.acme.finance.closeops.accrual.tier;

public final class AccrualBudgets {
    private AccrualBudgets() {}

    /** Starts a accrual budget in status idle. */
    public static AccrualBudget newAccrualBudget(String code, String label) {
        return new AccrualBudget(code, label, false, 0, "", "", "", AccrualBudgetStatus.IDLE);
    }
}
