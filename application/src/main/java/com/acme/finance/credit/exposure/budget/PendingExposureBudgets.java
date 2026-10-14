package com.acme.finance.credit.exposure.budget;

public final class PendingExposureBudgets {
    private PendingExposureBudgets() {}

    /** Starts a pending exposure budget in status draft. */
    public static PendingExposureBudget newPendingExposureBudget(String code, String title) {
        return new PendingExposureBudget(
                code,
                title,
                0,
                0.0,
                "",
                "",
                0,
                "",
                false,
                "",
                0,
                PendingExposureBudgetStatus.DRAFT);
    }
}
