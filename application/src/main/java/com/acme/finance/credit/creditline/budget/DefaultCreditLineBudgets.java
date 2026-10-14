package com.acme.finance.credit.creditline.budget;

public final class DefaultCreditLineBudgets {
    private DefaultCreditLineBudgets() {}

    /** Starts a default credit line budget in status open. */
    public static DefaultCreditLineBudget newDefaultCreditLineBudget(String code, String name) {
        return new DefaultCreditLineBudget(
                code,
                name,
                0.0,
                0,
                "",
                0,
                0.0,
                0,
                0,
                "",
                "",
                DefaultCreditLineBudgetStatus.OPEN);
    }
}
