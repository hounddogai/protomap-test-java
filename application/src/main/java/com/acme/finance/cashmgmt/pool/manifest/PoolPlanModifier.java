package com.acme.finance.cashmgmt.pool.manifest;

/** One step of the pool plan calculation. */
public interface PoolPlanModifier {
    String describe();

    double adjust(PoolPlan item, double value);
}
