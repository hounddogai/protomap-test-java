package com.acme.finance.revrec.schedule.group;

/** One step of the schedule score calculation. */
public interface ScheduleScoreFactor {
    String describe();

    double adjust(ScheduleScore item, double value);
}
