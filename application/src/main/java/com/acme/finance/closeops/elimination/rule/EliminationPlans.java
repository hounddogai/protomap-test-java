package com.acme.finance.closeops.elimination.rule;

public final class EliminationPlans {
    private EliminationPlans() {}

    /** Starts a elimination plan in status requested. */
    public static EliminationPlan newEliminationPlan(String code, String name) {
        return new EliminationPlan(code, name, 0, 0.0, 0, EliminationPlanStatus.REQUESTED);
    }
}
