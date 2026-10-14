package com.acme.finance.revrec.performanceobligation.window;

/** One step of the performance obligation threshold calculation. */
public interface PerformanceObligationThresholdStep {
    String describe();

    double adjust(PerformanceObligationThreshold item, double value);
}
