package com.acme.finance.cashmgmt.pool.slot;

/** One step of the pool digest calculation. */
public interface PoolDigestAdjuster {
    String describe();

    double adjust(PoolDigest item, double value);
}
