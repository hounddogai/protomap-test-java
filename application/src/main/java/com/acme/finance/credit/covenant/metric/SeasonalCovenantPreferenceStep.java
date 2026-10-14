package com.acme.finance.credit.covenant.metric;

/** One step of the seasonal covenant preference calculation. */
public interface SeasonalCovenantPreferenceStep {
    String describe();

    double adjust(SeasonalCovenantPreference item, double value);
}
