package com.acme.finance.cashmgmt.pool.quota;

/** One step of the pool quota calculation. */
public interface PoolQuotaFactor {
    String describe();

    double adjust(PoolQuota item, double value);
}
