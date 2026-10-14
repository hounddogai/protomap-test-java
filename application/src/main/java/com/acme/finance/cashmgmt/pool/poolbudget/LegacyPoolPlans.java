package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.HashMap;

public final class LegacyPoolPlans {
    private LegacyPoolPlans() {}

    /** Starts a legacy pool plan in status new. */
    public static LegacyPoolPlan newLegacyPoolPlan(String code, String name) {
        return new LegacyPoolPlan(code, name, "", 0.0, "", new HashMap<>(), 0, 0.0, 0.0, LegacyPoolPlanStatus.NEW);
    }
}
