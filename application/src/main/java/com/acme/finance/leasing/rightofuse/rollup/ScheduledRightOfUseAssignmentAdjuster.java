package com.acme.finance.leasing.rightofuse.rollup;

/** One step of the scheduled right of use assignment calculation. */
public interface ScheduledRightOfUseAssignmentAdjuster {
    String describe();

    double adjust(ScheduledRightOfUseAssignment item, double value);
}
