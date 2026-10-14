package com.acme.finance.cashmgmt.pool.metric;

/** One step of the pool metric calculation. */
public interface PoolMetricModifier {
    String describe();

    double adjust(PoolMetric item, double value);
}
