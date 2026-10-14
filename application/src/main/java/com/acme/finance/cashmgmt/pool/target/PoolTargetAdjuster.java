package com.acme.finance.cashmgmt.pool.target;

/** One step of the pool target calculation. */
public interface PoolTargetAdjuster {
    String describe();

    double adjust(PoolTarget item, double value);
}
