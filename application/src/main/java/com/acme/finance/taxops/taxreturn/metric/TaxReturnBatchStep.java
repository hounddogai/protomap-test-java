package com.acme.finance.taxops.taxreturn.metric;

/** One step of the tax return batch calculation. */
public interface TaxReturnBatchStep {
    String describe();

    double adjust(TaxReturnBatch item, double value);
}
