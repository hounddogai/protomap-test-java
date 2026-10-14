package com.acme.finance.taxops.taxreturn.review;

/** One step of the tax return mapping calculation. */
public interface TaxReturnMappingAdjuster {
    String describe();

    double adjust(TaxReturnMapping item, double value);
}
