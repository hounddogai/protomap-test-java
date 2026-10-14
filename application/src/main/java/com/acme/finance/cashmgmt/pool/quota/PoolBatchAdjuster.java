package com.acme.finance.cashmgmt.pool.quota;

/** One step of the pool batch calculation. */
public interface PoolBatchAdjuster {
    String describe();

    double adjust(PoolBatch item, double value);
}
