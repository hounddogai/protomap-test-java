package com.acme.finance.cashmgmt.pool.allocation;

/** One step of the pool group calculation. */
public interface PoolGroupModifier {
    String describe();

    double adjust(PoolGroup item, double value);
}
