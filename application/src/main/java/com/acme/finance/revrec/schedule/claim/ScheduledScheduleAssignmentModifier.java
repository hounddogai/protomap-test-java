package com.acme.finance.revrec.schedule.claim;

/** One step of the scheduled schedule assignment calculation. */
public interface ScheduledScheduleAssignmentModifier {
    String describe();

    double adjust(ScheduledScheduleAssignment item, double value);
}
