package com.acme.finance.spendctl.receipt.cycle;

public final class ReceiptBudgets {
    private ReceiptBudgets() {}

    /** Starts a receipt budget in status requested. */
    public static ReceiptBudget newReceiptBudget(String code, String label) {
        return new ReceiptBudget(code, label, 0, "", false, "", 0.0, 0, ReceiptBudgetStatus.REQUESTED);
    }
}
