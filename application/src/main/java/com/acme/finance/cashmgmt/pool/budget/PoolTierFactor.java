package com.acme.finance.cashmgmt.pool.budget;

/** One step of the pool tier calculation. */
public interface PoolTierFactor {
    String describe();

    double adjust(PoolTier item, double value);
}
