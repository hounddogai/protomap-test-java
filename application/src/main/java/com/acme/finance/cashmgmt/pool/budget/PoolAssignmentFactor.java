package com.acme.finance.cashmgmt.pool.budget;

/** One step of the pool assignment calculation. */
public interface PoolAssignmentFactor {
    String describe();

    double adjust(PoolAssignment item, double value);
}
