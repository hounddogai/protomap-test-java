package com.acme.finance.revrec.performanceobligation.adjustment;

/** One step of the performance obligation target calculation. */
public interface PerformanceObligationTargetModifier {
    String describe();

    double adjust(PerformanceObligationTarget item, double value);
}
