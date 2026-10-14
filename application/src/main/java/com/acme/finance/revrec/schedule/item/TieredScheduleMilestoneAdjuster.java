package com.acme.finance.revrec.schedule.item;

/** One step of the tiered schedule milestone calculation. */
public interface TieredScheduleMilestoneAdjuster {
    String describe();

    double adjust(TieredScheduleMilestone item, double value);
}
