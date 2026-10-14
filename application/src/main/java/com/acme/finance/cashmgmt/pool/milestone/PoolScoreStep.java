package com.acme.finance.cashmgmt.pool.milestone;

/** One step of the pool score calculation. */
public interface PoolScoreStep {
    String describe();

    double adjust(PoolScore item, double value);
}
