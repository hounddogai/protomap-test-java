package com.acme.finance.leasing.rightofuse.assignment;

/** One step of the right of use metric calculation. */
public interface RightOfUseMetricAdjuster {
    String describe();

    double adjust(RightOfUseMetric item, double value);
}
