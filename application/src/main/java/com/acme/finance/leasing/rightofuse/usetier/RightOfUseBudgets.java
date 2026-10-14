package com.acme.finance.leasing.rightofuse.usetier;

public final class RightOfUseBudgets {
    private RightOfUseBudgets() {}

    /** Starts a right of use budget in status created. */
    public static RightOfUseBudget newRightOfUseBudget(String code, String title) {
        return new RightOfUseBudget(code, title, 0, false, false, RightOfUseBudgetStatus.CREATED);
    }
}
