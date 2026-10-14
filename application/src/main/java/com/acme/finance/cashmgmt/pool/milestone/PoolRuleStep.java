package com.acme.finance.cashmgmt.pool.milestone;

/** One step of the pool rule calculation. */
public interface PoolRuleStep {
    String describe();

    double adjust(PoolRule item, double value);
}
