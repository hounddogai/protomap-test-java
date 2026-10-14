package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

/** One step of the tiered performance obligation exception calculation. */
public interface TieredPerformanceObligationExceptionModifier {
    String describe();

    double adjust(TieredPerformanceObligationException item, double value);
}
