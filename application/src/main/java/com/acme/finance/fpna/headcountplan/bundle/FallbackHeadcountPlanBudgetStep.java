package com.acme.finance.fpna.headcountplan.bundle;

/** One step of the fallback headcount plan budget calculation. */
public interface FallbackHeadcountPlanBudgetStep {
    String describe();

    double adjust(FallbackHeadcountPlanBudget item, double value);
}
