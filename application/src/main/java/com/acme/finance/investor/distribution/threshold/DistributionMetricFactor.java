package com.acme.finance.investor.distribution.threshold;

/** One step of the distribution metric calculation. */
public interface DistributionMetricFactor {
    String describe();

    double adjust(DistributionMetric item, double value);
}
