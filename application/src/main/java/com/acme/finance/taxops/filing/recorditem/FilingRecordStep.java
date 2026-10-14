package com.acme.finance.taxops.filing.recorditem;

/** One step of the filing record calculation. */
public interface FilingRecordStep {
    String describe();

    double adjust(FilingRecord item, double value);
}
