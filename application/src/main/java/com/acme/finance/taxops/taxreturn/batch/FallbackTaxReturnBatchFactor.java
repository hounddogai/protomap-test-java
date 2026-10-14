package com.acme.finance.taxops.taxreturn.batch;

/** One step of the fallback tax return batch calculation. */
public interface FallbackTaxReturnBatchFactor {
    String describe();

    double adjust(FallbackTaxReturnBatch item, double value);
}
