package com.acme.finance.cashmgmt.pool.budget;

/** One step of the pool override calculation. */
public interface PoolOverrideAdjuster {
    String describe();

    double adjust(PoolOverride item, double value);
}
