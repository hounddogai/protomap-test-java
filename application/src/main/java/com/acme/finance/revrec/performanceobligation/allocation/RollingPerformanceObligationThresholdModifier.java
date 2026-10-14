package com.acme.finance.revrec.performanceobligation.allocation;

/** One step of the rolling performance obligation threshold calculation. */
public interface RollingPerformanceObligationThresholdModifier {
    String describe();

    double adjust(RollingPerformanceObligationThreshold item, double value);
}
