package com.acme.finance.revrec.performanceobligation.claim;

/** One step of the performance obligation plan calculation. */
public interface PerformanceObligationPlanFactor {
    String describe();

    double adjust(PerformanceObligationPlan item, double value);
}
