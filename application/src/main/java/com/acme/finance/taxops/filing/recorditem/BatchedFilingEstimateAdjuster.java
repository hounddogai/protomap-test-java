package com.acme.finance.taxops.filing.recorditem;

/** One step of the batched filing estimate calculation. */
public interface BatchedFilingEstimateAdjuster {
    String describe();

    double adjust(BatchedFilingEstimate item, double value);
}
