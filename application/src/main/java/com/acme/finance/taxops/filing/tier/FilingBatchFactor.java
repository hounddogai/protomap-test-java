package com.acme.finance.taxops.filing.tier;

/** One step of the filing batch calculation. */
public interface FilingBatchFactor {
    String describe();

    double adjust(FilingBatch item, double value);
}
