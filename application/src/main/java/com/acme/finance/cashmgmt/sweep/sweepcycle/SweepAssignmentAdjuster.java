package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** One step of the sweep assignment calculation. */
public interface SweepAssignmentAdjuster {
    String describe();

    double adjust(SweepAssignment item, double value);
}
