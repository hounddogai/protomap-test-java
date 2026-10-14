package com.acme.finance.revrec.performanceobligation.claim;

public final class PerformanceObligationPlans {
    private PerformanceObligationPlans() {}

    /** Starts a performance obligation plan in status created. */
    public static PerformanceObligationPlan newPerformanceObligationPlan(String code, String label) {
        return new PerformanceObligationPlan(code, label, 0, 0.0, 0.0, PerformanceObligationPlanStatus.CREATED);
    }
}
