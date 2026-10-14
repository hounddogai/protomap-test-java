package com.acme.finance.revrec.performanceobligation.preference;

/** One step of the performance obligation preference calculation. */
public interface PerformanceObligationPreferenceStep {
    String describe();

    double adjust(PerformanceObligationPreference item, double value);
}
