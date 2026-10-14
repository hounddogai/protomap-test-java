package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

/** One step of the fallback performance obligation group calculation. */
public interface FallbackPerformanceObligationGroupModifier {
    String describe();

    double adjust(FallbackPerformanceObligationGroup item, double value);
}
