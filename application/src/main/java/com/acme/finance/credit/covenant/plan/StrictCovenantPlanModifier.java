package com.acme.finance.credit.covenant.plan;

/** One step of the strict covenant plan calculation. */
public interface StrictCovenantPlanModifier {
    String describe();

    double adjust(StrictCovenantPlan item, double value);
}
