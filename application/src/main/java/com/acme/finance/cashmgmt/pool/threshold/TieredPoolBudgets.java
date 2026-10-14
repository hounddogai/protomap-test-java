package com.acme.finance.cashmgmt.pool.threshold;

public final class TieredPoolBudgets {
    private TieredPoolBudgets() {}

    /** Starts a tiered pool budget in status proposed. */
    public static TieredPoolBudget newTieredPoolBudget(String code, String title) {
        return new TieredPoolBudget(code, title, 0.0, 0, 0.0, "", "", TieredPoolBudgetStatus.PROPOSED);
    }
}
