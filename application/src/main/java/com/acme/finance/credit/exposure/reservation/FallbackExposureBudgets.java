package com.acme.finance.credit.exposure.reservation;

public final class FallbackExposureBudgets {
    private FallbackExposureBudgets() {}

    /** Starts a fallback exposure budget in status created. */
    public static FallbackExposureBudget newFallbackExposureBudget(String code, String name) {
        return new FallbackExposureBudget(
                code,
                name,
                "",
                "",
                0,
                0,
                false,
                "",
                0,
                0.0,
                "",
                FallbackExposureBudgetStatus.CREATED);
    }
}
