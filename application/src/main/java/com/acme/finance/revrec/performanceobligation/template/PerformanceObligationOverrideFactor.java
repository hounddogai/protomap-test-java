package com.acme.finance.revrec.performanceobligation.template;

/** One step of the performance obligation override calculation. */
public interface PerformanceObligationOverrideFactor {
    String describe();

    double adjust(PerformanceObligationOverride item, double value);
}
