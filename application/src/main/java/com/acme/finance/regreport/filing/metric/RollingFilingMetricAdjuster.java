package com.acme.finance.regreport.filing.metric;

/** One step of the rolling filing metric calculation. */
public interface RollingFilingMetricAdjuster {
    String describe();

    double adjust(RollingFilingMetric item, double value);
}
