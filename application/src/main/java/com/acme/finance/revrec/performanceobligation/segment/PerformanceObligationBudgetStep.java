package com.acme.finance.revrec.performanceobligation.segment;

/** One step of the performance obligation budget calculation. */
public interface PerformanceObligationBudgetStep {
    String describe();

    double adjust(PerformanceObligationBudget item, double value);
}
