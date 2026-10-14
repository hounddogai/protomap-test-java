package com.acme.finance.revrec.schedule.group;

/** One step of the schedule bundle calculation. */
public interface ScheduleBundleAdjuster {
    String describe();

    double adjust(ScheduleBundle item, double value);
}
