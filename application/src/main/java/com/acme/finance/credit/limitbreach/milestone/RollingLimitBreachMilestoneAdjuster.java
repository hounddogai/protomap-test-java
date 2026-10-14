package com.acme.finance.credit.limitbreach.milestone;

/** One step of the rolling limit breach milestone calculation. */
public interface RollingLimitBreachMilestoneAdjuster {
    String describe();

    double adjust(RollingLimitBreachMilestone item, double value);
}
