package com.acme.finance.revrec.schedule.batch;

/** One step of the schedule override calculation. */
public interface ScheduleOverrideStep {
    String describe();

    double adjust(ScheduleOverride item, double value);
}
