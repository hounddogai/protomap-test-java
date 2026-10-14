package com.acme.finance.revrec.schedule.allocation;

/** One step of the schedule target calculation. */
public interface ScheduleTargetModifier {
    String describe();

    double adjust(ScheduleTarget item, double value);
}
