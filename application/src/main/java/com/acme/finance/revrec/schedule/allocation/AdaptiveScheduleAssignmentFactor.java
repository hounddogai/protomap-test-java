package com.acme.finance.revrec.schedule.allocation;

/** One step of the adaptive schedule assignment calculation. */
public interface AdaptiveScheduleAssignmentFactor {
    String describe();

    double adjust(AdaptiveScheduleAssignment item, double value);
}
