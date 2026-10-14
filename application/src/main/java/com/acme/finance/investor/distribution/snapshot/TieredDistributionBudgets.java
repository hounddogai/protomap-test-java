package com.acme.finance.investor.distribution.snapshot;

import java.util.HashMap;

public final class TieredDistributionBudgets {
    private TieredDistributionBudgets() {}

    /** Starts a tiered distribution budget in status new. */
    public static TieredDistributionBudget newTieredDistributionBudget(String code, String name) {
        return new TieredDistributionBudget(code, name, 0, 0.0, new HashMap<>(), 0, TieredDistributionBudgetStatus.NEW);
    }
}
