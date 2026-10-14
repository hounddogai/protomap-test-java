package com.acme.finance.taxops.filing.filingclaim;

/** One step of the filing preference calculation. */
public interface FilingPreferenceStep {
    String describe();

    double adjust(FilingPreference item, double value);
}
