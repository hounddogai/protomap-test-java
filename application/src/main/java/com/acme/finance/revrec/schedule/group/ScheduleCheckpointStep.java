package com.acme.finance.revrec.schedule.group;

/** One step of the schedule checkpoint calculation. */
public interface ScheduleCheckpointStep {
    String describe();

    double adjust(ScheduleCheckpoint item, double value);
}
