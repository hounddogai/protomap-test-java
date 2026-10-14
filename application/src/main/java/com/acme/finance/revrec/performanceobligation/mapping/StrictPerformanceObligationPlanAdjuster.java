package com.acme.finance.revrec.performanceobligation.mapping;

/** One step of the strict performance obligation plan calculation. */
public interface StrictPerformanceObligationPlanAdjuster {
    String describe();

    double adjust(StrictPerformanceObligationPlan item, double value);
}
