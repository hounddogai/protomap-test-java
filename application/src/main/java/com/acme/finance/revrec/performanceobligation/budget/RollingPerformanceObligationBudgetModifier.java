package com.acme.finance.revrec.performanceobligation.budget;

/** One step of the rolling performance obligation budget calculation. */
public interface RollingPerformanceObligationBudgetModifier {
    String describe();

    double adjust(RollingPerformanceObligationBudget item, double value);
}
