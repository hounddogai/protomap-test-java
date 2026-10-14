package com.acme.finance.credit.covenant.rollup;

public final class CovenantPlans {
    private CovenantPlans() {}

    /** Starts a covenant plan in status open. */
    public static CovenantPlan newCovenantPlan(String code, String name) {
        return new CovenantPlan(code, name, "", "", "", 0.0, CovenantPlanStatus.OPEN);
    }
}
