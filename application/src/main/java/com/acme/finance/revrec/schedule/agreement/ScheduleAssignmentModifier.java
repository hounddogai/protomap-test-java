package com.acme.finance.revrec.schedule.agreement;

/** One step of the schedule assignment calculation. */
public interface ScheduleAssignmentModifier {
    String describe();

    double adjust(ScheduleAssignment item, double value);
}
