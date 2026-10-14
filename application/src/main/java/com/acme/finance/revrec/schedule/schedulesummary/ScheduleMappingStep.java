package com.acme.finance.revrec.schedule.schedulesummary;

/** One step of the schedule mapping calculation. */
public interface ScheduleMappingStep {
    String describe();

    double adjust(ScheduleMapping item, double value);
}
