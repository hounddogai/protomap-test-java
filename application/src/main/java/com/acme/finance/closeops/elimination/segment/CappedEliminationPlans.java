package com.acme.finance.closeops.elimination.segment;

import java.util.HashMap;

public final class CappedEliminationPlans {
    private CappedEliminationPlans() {}

    /** Starts a capped elimination plan in status idle. */
    public static CappedEliminationPlan newCappedEliminationPlan(String code, String name) {
        return new CappedEliminationPlan(
                code,
                name,
                "",
                "",
                0.0,
                0,
                0,
                "",
                new HashMap<>(),
                0.0,
                CappedEliminationPlanStatus.IDLE);
    }
}
