package com.acme.finance.spendctl.spendlimit.preference;

/** One step of the spend limit preference calculation. */
public interface SpendLimitPreferenceStep {
    String describe();

    double adjust(SpendLimitPreference item, double value);
}
