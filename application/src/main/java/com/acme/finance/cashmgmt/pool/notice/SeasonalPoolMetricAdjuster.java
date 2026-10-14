package com.acme.finance.cashmgmt.pool.notice;

/** One step of the seasonal pool metric calculation. */
public interface SeasonalPoolMetricAdjuster {
    String describe();

    double adjust(SeasonalPoolMetric item, double value);
}
