package com.acme.finance.credit.covenant.plan;

public final class StrictCovenantPlans {
    private StrictCovenantPlans() {}

    /** Starts a strict covenant plan in status new. */
    public static StrictCovenantPlan newStrictCovenantPlan(String code, String name) {
        return new StrictCovenantPlan(code, name, "", "", "", 0.0, StrictCovenantPlanStatus.NEW);
    }
}
