package com.acme.finance.regreport.statutoryreturn.claim;

/** One step of the statutory return milestone calculation. */
public interface StatutoryReturnMilestoneModifier {
    String describe();

    double adjust(StatutoryReturnMilestone item, double value);
}
