package com.acme.finance.spendctl.spendlimit.bundle;

/** One step of the scheduled spend limit milestone calculation. */
public interface ScheduledSpendLimitMilestoneModifier {
    String describe();

    double adjust(ScheduledSpendLimitMilestone item, double value);
}
