package com.acme.finance.leasing.rightofuse.proposal;

/** One step of the adaptive right of use schedule calculation. */
public interface AdaptiveRightOfUseScheduleStep {
    String describe();

    double adjust(AdaptiveRightOfUseSchedule item, double value);
}
