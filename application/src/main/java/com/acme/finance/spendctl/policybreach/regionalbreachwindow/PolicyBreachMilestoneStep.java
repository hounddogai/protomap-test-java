package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

/** One step of the policy breach milestone calculation. */
public interface PolicyBreachMilestoneStep {
    String describe();

    double adjust(PolicyBreachMilestone item, double value);
}
