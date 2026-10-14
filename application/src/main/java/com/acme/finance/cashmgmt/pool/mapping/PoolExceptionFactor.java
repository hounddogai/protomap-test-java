package com.acme.finance.cashmgmt.pool.mapping;

/** One step of the pool exception calculation. */
public interface PoolExceptionFactor {
    String describe();

    double adjust(PoolException item, double value);
}
