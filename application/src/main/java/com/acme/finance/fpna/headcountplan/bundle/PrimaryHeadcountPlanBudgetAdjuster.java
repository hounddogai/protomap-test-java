package com.acme.finance.fpna.headcountplan.bundle;

/** One step of the primary headcount plan budget calculation. */
public interface PrimaryHeadcountPlanBudgetAdjuster {
    String describe();

    double adjust(PrimaryHeadcountPlanBudget item, double value);
}
