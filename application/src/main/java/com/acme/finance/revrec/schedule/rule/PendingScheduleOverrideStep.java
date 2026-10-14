package com.acme.finance.revrec.schedule.rule;

/** One step of the pending schedule override calculation. */
public interface PendingScheduleOverrideStep {
    String describe();

    double adjust(PendingScheduleOverride item, double value);
}
