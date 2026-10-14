package com.acme.finance.fpna.planversion.preference;

/** One step of the plan version budget calculation. */
public interface PlanVersionBudgetFactor {
    String describe();

    double adjust(PlanVersionBudget item, double value);
}
