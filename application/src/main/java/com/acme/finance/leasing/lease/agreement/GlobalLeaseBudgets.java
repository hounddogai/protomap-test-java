package com.acme.finance.leasing.lease.agreement;

public final class GlobalLeaseBudgets {
    private GlobalLeaseBudgets() {}

    /** Starts a global lease budget in status new. */
    public static GlobalLeaseBudget newGlobalLeaseBudget(String code, String label) {
        return new GlobalLeaseBudget(code, label, 0.0, 0, 0.0, 0.0, "", GlobalLeaseBudgetStatus.NEW);
    }
}
