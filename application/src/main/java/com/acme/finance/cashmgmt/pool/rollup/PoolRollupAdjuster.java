package com.acme.finance.cashmgmt.pool.rollup;

/** One step of the pool rollup calculation. */
public interface PoolRollupAdjuster {
    String describe();

    double adjust(PoolRollup item, double value);
}
