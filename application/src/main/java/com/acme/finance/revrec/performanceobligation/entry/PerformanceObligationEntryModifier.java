package com.acme.finance.revrec.performanceobligation.entry;

/** One step of the performance obligation entry calculation. */
public interface PerformanceObligationEntryModifier {
    String describe();

    double adjust(PerformanceObligationEntry item, double value);
}
