package com.acme.finance.revrec.schedule.claim;

/** One step of the regional schedule item calculation. */
public interface RegionalScheduleItemStep {
    String describe();

    double adjust(RegionalScheduleItem item, double value);
}
