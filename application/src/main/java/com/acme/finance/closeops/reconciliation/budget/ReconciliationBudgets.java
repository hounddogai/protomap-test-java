package com.acme.finance.closeops.reconciliation.budget;

public final class ReconciliationBudgets {
    private ReconciliationBudgets() {}

    /** Starts a reconciliation budget in status requested. */
    public static ReconciliationBudget newReconciliationBudget(String code, String title) {
        return new ReconciliationBudget(code, title, 0, 0, 0, false, "", ReconciliationBudgetStatus.REQUESTED);
    }
}
