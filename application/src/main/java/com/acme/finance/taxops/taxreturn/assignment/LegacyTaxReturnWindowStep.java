package com.acme.finance.taxops.taxreturn.assignment;

/** One step of the legacy tax return window calculation. */
public interface LegacyTaxReturnWindowStep {
    String describe();

    double adjust(LegacyTaxReturnWindow item, double value);
}
