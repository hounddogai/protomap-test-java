package com.acme.finance.revrec.performanceobligation.mapping;

public final class StrictPerformanceObligationPlans {
    private StrictPerformanceObligationPlans() {}

    /** Starts a strict performance obligation plan in status new. */
    public static StrictPerformanceObligationPlan newStrictPerformanceObligationPlan(String code, String title) {
        return new StrictPerformanceObligationPlan(
                code,
                title,
                0.0,
                "",
                0.0,
                0.0,
                0,
                "",
                0,
                StrictPerformanceObligationPlanStatus.NEW);
    }
}
