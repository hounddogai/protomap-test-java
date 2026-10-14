package com.acme.finance.spendctl.receipt.receiptscore;

public final class FallbackReceiptBudgets {
    private FallbackReceiptBudgets() {}

    /** Starts a fallback receipt budget in status open. */
    public static FallbackReceiptBudget newFallbackReceiptBudget(String code, String label) {
        return new FallbackReceiptBudget(code, label, "", 0, 0.0, 0, "", 0, FallbackReceiptBudgetStatus.OPEN);
    }
}
