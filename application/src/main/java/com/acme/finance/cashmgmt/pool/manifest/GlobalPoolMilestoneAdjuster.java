package com.acme.finance.cashmgmt.pool.manifest;

/** One step of the global pool milestone calculation. */
public interface GlobalPoolMilestoneAdjuster {
    String describe();

    double adjust(GlobalPoolMilestone item, double value);
}
