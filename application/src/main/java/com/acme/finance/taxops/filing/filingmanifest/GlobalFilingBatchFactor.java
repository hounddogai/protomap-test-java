package com.acme.finance.taxops.filing.filingmanifest;

/** One step of the global filing batch calculation. */
public interface GlobalFilingBatchFactor {
    String describe();

    double adjust(GlobalFilingBatch item, double value);
}
