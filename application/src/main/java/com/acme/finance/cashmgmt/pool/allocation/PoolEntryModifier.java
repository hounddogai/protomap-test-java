package com.acme.finance.cashmgmt.pool.allocation;

/** One step of the pool entry calculation. */
public interface PoolEntryModifier {
    String describe();

    double adjust(PoolEntry item, double value);
}
