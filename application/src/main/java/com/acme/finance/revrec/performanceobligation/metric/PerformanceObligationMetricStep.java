package com.acme.finance.revrec.performanceobligation.metric;

/** One step of the performance obligation metric calculation. */
public interface PerformanceObligationMetricStep {
    String describe();

    double adjust(PerformanceObligationMetric item, double value);
}
