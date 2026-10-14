package com.acme.finance.revrec.schedule.slot;

/** One step of the schedule rule calculation. */
public interface ScheduleRuleModifier {
    String describe();

    double adjust(ScheduleRule item, double value);
}
