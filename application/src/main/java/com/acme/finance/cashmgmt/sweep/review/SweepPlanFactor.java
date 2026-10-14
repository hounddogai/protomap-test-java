package com.acme.finance.cashmgmt.sweep.review;

/** One step of the sweep plan calculation. */
public interface SweepPlanFactor {
    String describe();

    double adjust(SweepPlan item, double value);
}
