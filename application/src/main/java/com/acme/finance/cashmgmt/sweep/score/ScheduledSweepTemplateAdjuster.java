package com.acme.finance.cashmgmt.sweep.score;

/** One step of the scheduled sweep template calculation. */
public interface ScheduledSweepTemplateAdjuster {
    String describe();

    double adjust(ScheduledSweepTemplate item, double value);
}
