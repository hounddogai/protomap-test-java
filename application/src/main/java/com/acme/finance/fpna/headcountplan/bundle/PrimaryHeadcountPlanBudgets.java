package com.acme.finance.fpna.headcountplan.bundle;

public final class PrimaryHeadcountPlanBudgets {
    private PrimaryHeadcountPlanBudgets() {}

    /** Starts a primary headcount plan budget in status requested. */
    public static PrimaryHeadcountPlanBudget newPrimaryHeadcountPlanBudget(String code, String label) {
        return new PrimaryHeadcountPlanBudget(code, label, "", 0.0, 0.0, PrimaryHeadcountPlanBudgetStatus.REQUESTED);
    }
}
