package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** One step of the legacy performance obligation preference calculation. */
public interface LegacyPerformanceObligationPreferenceModifier {
    String describe();

    double adjust(LegacyPerformanceObligationPreference item, double value);
}
