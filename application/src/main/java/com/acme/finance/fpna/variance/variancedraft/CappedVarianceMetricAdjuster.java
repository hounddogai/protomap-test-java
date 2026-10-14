package com.acme.finance.fpna.variance.variancedraft;

/** One step of the capped variance metric calculation. */
public interface CappedVarianceMetricAdjuster {
    String describe();

    double adjust(CappedVarianceMetric item, double value);
}
