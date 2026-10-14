package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** One step of the fallback performance obligation cycle calculation. */
public interface FallbackPerformanceObligationCycleFactor {
    String describe();

    double adjust(FallbackPerformanceObligationCycle item, double value);
}
