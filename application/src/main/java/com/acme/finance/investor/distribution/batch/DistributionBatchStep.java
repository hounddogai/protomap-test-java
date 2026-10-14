package com.acme.finance.investor.distribution.batch;

/** One step of the distribution batch calculation. */
public interface DistributionBatchStep {
    String describe();

    double adjust(DistributionBatch item, double value);
}
