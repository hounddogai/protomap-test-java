package com.acme.finance.cashmgmt.pool.rollup;

/** One step of the pool preference calculation. */
public interface PoolPreferenceStep {
    String describe();

    double adjust(PoolPreference item, double value);
}
