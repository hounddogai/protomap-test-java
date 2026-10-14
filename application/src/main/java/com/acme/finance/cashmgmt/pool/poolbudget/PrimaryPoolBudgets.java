package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.HashMap;

public final class PrimaryPoolBudgets {
    private PrimaryPoolBudgets() {}

    /** Starts a primary pool budget in status created. */
    public static PrimaryPoolBudget newPrimaryPoolBudget(String code, String title) {
        return new PrimaryPoolBudget(
                code,
                title,
                "",
                false,
                0.0,
                0.0,
                new HashMap<>(),
                "",
                PrimaryPoolBudgetStatus.CREATED);
    }
}
