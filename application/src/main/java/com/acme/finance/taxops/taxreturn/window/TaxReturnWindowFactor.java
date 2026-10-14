package com.acme.finance.taxops.taxreturn.window;

/** One step of the tax return window calculation. */
public interface TaxReturnWindowFactor {
    String describe();

    double adjust(TaxReturnWindow item, double value);
}
