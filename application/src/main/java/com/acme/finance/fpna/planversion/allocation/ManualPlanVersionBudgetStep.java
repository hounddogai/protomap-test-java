package com.acme.finance.fpna.planversion.allocation;

/** One step of the manual plan version budget calculation. */
public interface ManualPlanVersionBudgetStep {
    String describe();

    double adjust(ManualPlanVersionBudget item, double value);
}
