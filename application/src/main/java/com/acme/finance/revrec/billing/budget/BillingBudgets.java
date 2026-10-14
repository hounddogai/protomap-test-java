package com.acme.finance.revrec.billing.budget;

public final class BillingBudgets {
    private BillingBudgets() {}

    /** Starts a billing budget in status requested. */
    public static BillingBudget newBillingBudget(String code, String title) {
        return new BillingBudget(code, title, false, false, 0, false, BillingBudgetStatus.REQUESTED);
    }
}
