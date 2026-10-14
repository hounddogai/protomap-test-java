package com.acme.finance.spendctl.spendlimit.limitpreference;

/** One step of the default spend limit preference calculation. */
public interface DefaultSpendLimitPreferenceModifier {
    String describe();

    double adjust(DefaultSpendLimitPreference item, double value);
}
