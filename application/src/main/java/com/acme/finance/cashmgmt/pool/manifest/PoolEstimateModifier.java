package com.acme.finance.cashmgmt.pool.manifest;

/** One step of the pool estimate calculation. */
public interface PoolEstimateModifier {
    String describe();

    double adjust(PoolEstimate item, double value);
}
