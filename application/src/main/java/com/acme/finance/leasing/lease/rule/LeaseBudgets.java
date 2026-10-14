package com.acme.finance.leasing.lease.rule;

public final class LeaseBudgets {
    private LeaseBudgets() {}

    /** Starts a lease budget in status idle. */
    public static LeaseBudget newLeaseBudget(String code, String title) {
        return new LeaseBudget(code, title, "", "", "", 0, LeaseBudgetStatus.IDLE);
    }
}
