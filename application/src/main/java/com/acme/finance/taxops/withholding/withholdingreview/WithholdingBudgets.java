package com.acme.finance.taxops.withholding.withholdingreview;

public final class WithholdingBudgets {
    private WithholdingBudgets() {}

    /** Starts a withholding budget in status open. */
    public static WithholdingBudget newWithholdingBudget(String code, String title) {
        return new WithholdingBudget(code, title, "", false, 0.0, "", 0, WithholdingBudgetStatus.OPEN);
    }
}
