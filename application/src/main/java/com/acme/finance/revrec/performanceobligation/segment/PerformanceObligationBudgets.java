package com.acme.finance.revrec.performanceobligation.segment;

public final class PerformanceObligationBudgets {
    private PerformanceObligationBudgets() {}

    /** Starts a performance obligation budget in status idle. */
    public static PerformanceObligationBudget newPerformanceObligationBudget(String code, String title) {
        return new PerformanceObligationBudget(code, title, "", 0, 0, 0, PerformanceObligationBudgetStatus.IDLE);
    }
}
