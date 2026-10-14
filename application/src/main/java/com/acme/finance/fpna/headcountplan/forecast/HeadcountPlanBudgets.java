package com.acme.finance.fpna.headcountplan.forecast;

public final class HeadcountPlanBudgets {
    private HeadcountPlanBudgets() {}

    /** Starts a headcount plan budget in status requested. */
    public static HeadcountPlanBudget newHeadcountPlanBudget(String code, String name) {
        return new HeadcountPlanBudget(code, name, 0.0, 0, false, false, HeadcountPlanBudgetStatus.REQUESTED);
    }
}
