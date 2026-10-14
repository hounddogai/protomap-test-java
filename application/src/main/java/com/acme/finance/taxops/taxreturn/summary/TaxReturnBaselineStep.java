package com.acme.finance.taxops.taxreturn.summary;

/** One step of the tax return baseline calculation. */
public interface TaxReturnBaselineStep {
    String describe();

    double adjust(TaxReturnBaseline item, double value);
}
