package com.acme.finance.leasing.rightofuse.draft;

/** One step of the right of use milestone calculation. */
public interface RightOfUseMilestoneAdjuster {
    String describe();

    double adjust(RightOfUseMilestone item, double value);
}
