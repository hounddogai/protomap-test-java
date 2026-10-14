package com.acme.finance.credit.exposure.bundle;

public final class CappedExposureBudgets {
    private CappedExposureBudgets() {}

    /** Starts a capped exposure budget in status proposed. */
    public static CappedExposureBudget newCappedExposureBudget(String code, String title) {
        return new CappedExposureBudget(code, title, 0, 0, 0, CappedExposureBudgetStatus.PROPOSED);
    }
}
