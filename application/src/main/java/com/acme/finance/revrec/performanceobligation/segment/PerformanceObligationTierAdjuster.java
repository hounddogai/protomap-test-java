package com.acme.finance.revrec.performanceobligation.segment;

/** One step of the performance obligation tier calculation. */
public interface PerformanceObligationTierAdjuster {
    String describe();

    double adjust(PerformanceObligationTier item, double value);
}
