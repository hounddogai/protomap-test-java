package com.acme.finance.credit.covenant.milestone;

/** One step of the covenant milestone calculation. */
public interface CovenantMilestoneModifier {
    String describe();

    double adjust(CovenantMilestone item, double value);
}
