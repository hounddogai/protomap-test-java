package com.acme.finance.leasing.rightofuse.metric;

/** One step of the weighted right of use metric calculation. */
public interface WeightedRightOfUseMetricAdjuster {
    String describe();

    double adjust(WeightedRightOfUseMetric item, double value);
}
