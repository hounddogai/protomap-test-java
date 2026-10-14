package com.acme.finance.fpna.planversion.preference;

public final class PlanVersionBudgets {
    private PlanVersionBudgets() {}

    /** Starts a plan version budget in status draft. */
    public static PlanVersionBudget newPlanVersionBudget(String code, String name) {
        return new PlanVersionBudget(code, name, "", 0.0, 0, 0, 0.0, 0.0, 0.0, "", PlanVersionBudgetStatus.DRAFT);
    }
}
