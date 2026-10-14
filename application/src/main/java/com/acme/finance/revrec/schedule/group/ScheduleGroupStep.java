package com.acme.finance.revrec.schedule.group;

/** One step of the schedule group calculation. */
public interface ScheduleGroupStep {
    String describe();

    double adjust(ScheduleGroup item, double value);
}
