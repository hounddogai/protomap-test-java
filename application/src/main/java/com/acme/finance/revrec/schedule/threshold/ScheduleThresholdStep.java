package com.acme.finance.revrec.schedule.threshold;

/** One step of the schedule threshold calculation. */
public interface ScheduleThresholdStep {
    String describe();

    double adjust(ScheduleThreshold item, double value);
}
