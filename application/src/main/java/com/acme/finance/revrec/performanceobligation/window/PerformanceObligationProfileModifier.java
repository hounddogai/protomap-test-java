package com.acme.finance.revrec.performanceobligation.window;

/** One step of the performance obligation profile calculation. */
public interface PerformanceObligationProfileModifier {
    String describe();

    double adjust(PerformanceObligationProfile item, double value);
}
