package com.acme.finance.revrec.deferral.schedule;

/** One step of the deferral schedule calculation. */
public interface DeferralScheduleStep {
    String describe();

    double adjust(DeferralSchedule item, double value);
}
