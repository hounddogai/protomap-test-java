package com.acme.finance.cashmgmt.pool.template;

/** One step of the pool slot calculation. */
public interface PoolSlotFactor {
    String describe();

    double adjust(PoolSlot item, double value);
}
