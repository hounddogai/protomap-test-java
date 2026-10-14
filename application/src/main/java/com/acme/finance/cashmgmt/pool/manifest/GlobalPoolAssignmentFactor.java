package com.acme.finance.cashmgmt.pool.manifest;

/** One step of the global pool assignment calculation. */
public interface GlobalPoolAssignmentFactor {
    String describe();

    double adjust(GlobalPoolAssignment item, double value);
}
