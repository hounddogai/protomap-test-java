package com.acme.finance.fpna.planversion.profile;

/** One step of the pending plan version budget calculation. */
public interface PendingPlanVersionBudgetFactor {
    String describe();

    double adjust(PendingPlanVersionBudget item, double value);
}
