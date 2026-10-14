package com.acme.finance.revrec.performanceobligation.entry;

/** One step of the performance obligation group calculation. */
public interface PerformanceObligationGroupStep {
    String describe();

    double adjust(PerformanceObligationGroup item, double value);
}
