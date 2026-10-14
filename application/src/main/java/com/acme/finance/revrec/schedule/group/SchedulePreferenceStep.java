package com.acme.finance.revrec.schedule.group;

/** One step of the schedule preference calculation. */
public interface SchedulePreferenceStep {
    String describe();

    double adjust(SchedulePreference item, double value);
}
