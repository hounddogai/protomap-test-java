package com.acme.finance.taxops.taxreturn.window;

/** One step of the legacy tax return record calculation. */
public interface LegacyTaxReturnRecordFactor {
    String describe();

    double adjust(LegacyTaxReturnRecord item, double value);
}
