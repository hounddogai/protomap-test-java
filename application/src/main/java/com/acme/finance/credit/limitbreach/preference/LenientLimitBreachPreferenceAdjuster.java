package com.acme.finance.credit.limitbreach.preference;

/** One step of the lenient limit breach preference calculation. */
public interface LenientLimitBreachPreferenceAdjuster {
    String describe();

    double adjust(LenientLimitBreachPreference item, double value);
}
