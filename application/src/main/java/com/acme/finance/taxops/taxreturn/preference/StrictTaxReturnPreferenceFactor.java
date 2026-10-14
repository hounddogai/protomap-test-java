package com.acme.finance.taxops.taxreturn.preference;

/** One step of the strict tax return preference calculation. */
public interface StrictTaxReturnPreferenceFactor {
    String describe();

    double adjust(StrictTaxReturnPreference item, double value);
}
