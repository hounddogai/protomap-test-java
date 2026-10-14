package com.acme.finance.revrec.schedule.agreement;

/** One step of the schedule snapshot calculation. */
public interface ScheduleSnapshotStep {
    String describe();

    double adjust(ScheduleSnapshot item, double value);
}
