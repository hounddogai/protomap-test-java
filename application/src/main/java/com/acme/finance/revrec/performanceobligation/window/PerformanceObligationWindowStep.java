package com.acme.finance.revrec.performanceobligation.window;

/** One step of the performance obligation window calculation. */
public interface PerformanceObligationWindowStep {
    String describe();

    double adjust(PerformanceObligationWindow item, double value);
}
