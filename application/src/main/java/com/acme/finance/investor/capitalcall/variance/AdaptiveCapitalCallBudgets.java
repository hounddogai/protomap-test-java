package com.acme.finance.investor.capitalcall.variance;

public final class AdaptiveCapitalCallBudgets {
    private AdaptiveCapitalCallBudgets() {}

    /** Starts a adaptive capital call budget in status open. */
    public static AdaptiveCapitalCallBudget newAdaptiveCapitalCallBudget(String code, String name) {
        return new AdaptiveCapitalCallBudget(
                code,
                name,
                0,
                0,
                "",
                "",
                "",
                0.0,
                0,
                0.0,
                0.0,
                AdaptiveCapitalCallBudgetStatus.OPEN);
    }
}
