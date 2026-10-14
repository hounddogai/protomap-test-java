package com.acme.finance.spendctl.purchasecard.budget;

public final class PurchaseCardBudgets {
    private PurchaseCardBudgets() {}

    /** Starts a purchase card budget in status new. */
    public static PurchaseCardBudget newPurchaseCardBudget(String code, String label) {
        return new PurchaseCardBudget(code, label, false, 0.0, 0.0, 0, 0, "", "", "", "", PurchaseCardBudgetStatus.NEW);
    }
}
