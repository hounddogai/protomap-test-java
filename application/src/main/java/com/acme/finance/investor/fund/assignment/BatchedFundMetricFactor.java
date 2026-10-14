package com.acme.finance.investor.fund.assignment;

/** One step of the batched fund metric calculation. */
public interface BatchedFundMetricFactor {
    String describe();

    double adjust(BatchedFundMetric item, double value);
}
