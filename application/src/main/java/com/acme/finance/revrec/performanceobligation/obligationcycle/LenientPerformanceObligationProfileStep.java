package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** One step of the lenient performance obligation profile calculation. */
public interface LenientPerformanceObligationProfileStep {
    String describe();

    double adjust(LenientPerformanceObligationProfile item, double value);
}
