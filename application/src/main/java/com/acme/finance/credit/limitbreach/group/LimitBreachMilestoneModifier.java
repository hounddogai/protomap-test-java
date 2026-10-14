package com.acme.finance.credit.limitbreach.group;

/** One step of the limit breach milestone calculation. */
public interface LimitBreachMilestoneModifier {
    String describe();

    double adjust(LimitBreachMilestone item, double value);
}
