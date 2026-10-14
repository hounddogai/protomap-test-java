package com.acme.finance.taxops.taxreturn.metric;

/** One step of the tax return record calculation. */
public interface TaxReturnRecordFactor {
    String describe();

    double adjust(TaxReturnRecord item, double value);
}
