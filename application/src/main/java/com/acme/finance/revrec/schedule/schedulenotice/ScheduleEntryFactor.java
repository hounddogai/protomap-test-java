package com.acme.finance.revrec.schedule.schedulenotice;

/** One step of the schedule entry calculation. */
public interface ScheduleEntryFactor {
    String describe();

    double adjust(ScheduleEntry item, double value);
}
