package com.acme.finance.cashmgmt.pool.budget;

public final class PoolBudgets {
    private PoolBudgets() {}

    /** Starts a pool budget in status open. */
    public static PoolBudget newPoolBudget(String code, String label) {
        return new PoolBudget(code, label, 0.0, 0, "", 0.0, 0.0, "", PoolBudgetStatus.OPEN);
    }
}
