package com.acme.finance.fpna.headcountplan.forecast;

/** One step of the headcount plan budget calculation. */
public interface HeadcountPlanBudgetAdjuster {
    String describe();

    double adjust(HeadcountPlanBudget item, double value);
}
