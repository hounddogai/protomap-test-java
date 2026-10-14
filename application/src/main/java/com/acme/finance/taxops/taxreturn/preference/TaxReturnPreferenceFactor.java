package com.acme.finance.taxops.taxreturn.preference;

/** One step of the tax return preference calculation. */
public interface TaxReturnPreferenceFactor {
    String describe();

    double adjust(TaxReturnPreference item, double value);
}
