package com.acme.finance.revrec.schedule.claim;

/** One step of the schedule claim calculation. */
public interface ScheduleClaimStep {
    String describe();

    double adjust(ScheduleClaim item, double value);
}
