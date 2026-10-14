package com.acme.finance.investor.fund.preference;

/** One step of the fallback fund preference calculation. */
public interface FallbackFundPreferenceFactor {
    String describe();

    double adjust(FallbackFundPreference item, double value);
}
