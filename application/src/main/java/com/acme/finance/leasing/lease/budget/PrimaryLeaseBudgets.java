package com.acme.finance.leasing.lease.budget;

public final class PrimaryLeaseBudgets {
    private PrimaryLeaseBudgets() {}

    /** Starts a primary lease budget in status requested. */
    public static PrimaryLeaseBudget newPrimaryLeaseBudget(String code, String title) {
        return new PrimaryLeaseBudget(code, title, 0.0, 0, "", false, 0, "", "", PrimaryLeaseBudgetStatus.REQUESTED);
    }
}
