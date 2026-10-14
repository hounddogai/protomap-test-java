package com.acme.finance.investor.capitalcall.milestone;

/** One step of the capital call batch calculation. */
public interface CapitalCallBatchFactor {
    String describe();

    double adjust(CapitalCallBatch item, double value);
}
