package com.acme.finance.leasing.rightofuse.digest;

/** One step of the rolling right of use milestone calculation. */
public interface RollingRightOfUseMilestoneModifier {
    String describe();

    double adjust(RollingRightOfUseMilestone item, double value);
}
