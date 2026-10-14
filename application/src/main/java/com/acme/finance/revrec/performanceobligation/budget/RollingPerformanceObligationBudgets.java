package com.acme.finance.revrec.performanceobligation.budget;

import java.util.HashMap;

public final class RollingPerformanceObligationBudgets {
    private RollingPerformanceObligationBudgets() {}

    /** Starts a rolling performance obligation budget in status open. */
    public static RollingPerformanceObligationBudget newRollingPerformanceObligationBudget(String code, String name) {
        return new RollingPerformanceObligationBudget(
                code,
                name,
                0.0,
                "",
                0.0,
                new HashMap<>(),
                0,
                "",
                0.0,
                0.0,
                0,
                RollingPerformanceObligationBudgetStatus.OPEN);
    }
}
