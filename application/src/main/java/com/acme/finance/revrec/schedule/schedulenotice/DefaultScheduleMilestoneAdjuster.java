package com.acme.finance.revrec.schedule.schedulenotice;

/** One step of the default schedule milestone calculation. */
public interface DefaultScheduleMilestoneAdjuster {
    String describe();

    double adjust(DefaultScheduleMilestone item, double value);
}
