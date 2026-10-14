package com.acme.finance.taxops.taxreturn.snapshot;

/** One step of the tax return profile calculation. */
public interface TaxReturnProfileAdjuster {
    String describe();

    double adjust(TaxReturnProfile item, double value);
}
