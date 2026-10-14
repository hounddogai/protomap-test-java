package com.acme.finance.revrec.schedule.item;

/** One step of the schedule item calculation. */
public interface ScheduleItemModifier {
    String describe();

    double adjust(ScheduleItem item, double value);
}
