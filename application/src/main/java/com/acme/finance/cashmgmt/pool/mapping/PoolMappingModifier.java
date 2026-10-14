package com.acme.finance.cashmgmt.pool.mapping;

/** One step of the pool mapping calculation. */
public interface PoolMappingModifier {
    String describe();

    double adjust(PoolMapping item, double value);
}
