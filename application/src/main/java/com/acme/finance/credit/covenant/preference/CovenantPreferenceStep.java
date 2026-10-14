package com.acme.finance.credit.covenant.preference;

/** One step of the covenant preference calculation. */
public interface CovenantPreferenceStep {
    String describe();

    double adjust(CovenantPreference item, double value);
}
