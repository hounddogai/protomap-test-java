package com.acme.finance.revrec.performanceobligation.obligationentry;

/** One step of the fallback performance obligation entry calculation. */
public interface FallbackPerformanceObligationEntryModifier {
    String describe();

    double adjust(FallbackPerformanceObligationEntry item, double value);
}
