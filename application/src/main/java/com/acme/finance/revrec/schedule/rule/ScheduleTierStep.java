package com.acme.finance.revrec.schedule.rule;

/** One step of the schedule tier calculation. */
public interface ScheduleTierStep {
    String describe();

    double adjust(ScheduleTier item, double value);
}
