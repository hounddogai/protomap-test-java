package com.acme.finance.taxops.taxreturn.policy;

/** One step of the tax return request calculation. */
public interface TaxReturnRequestAdjuster {
    String describe();

    double adjust(TaxReturnRequest item, double value);
}
