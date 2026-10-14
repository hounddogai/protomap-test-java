package com.acme.finance.cashmgmt.pool.rollup;

/** One step of the pool threshold calculation. */
public interface PoolThresholdAdjuster {
    String describe();

    double adjust(PoolThreshold item, double value);
}
