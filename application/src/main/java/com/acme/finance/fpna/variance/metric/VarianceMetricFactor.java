package com.acme.finance.fpna.variance.metric;

/** One step of the variance metric calculation. */
public interface VarianceMetricFactor {
    String describe();

    double adjust(VarianceMetric item, double value);
}
