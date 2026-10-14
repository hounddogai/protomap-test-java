package com.acme.finance.fpna.driver.plan;

import java.util.HashMap;

public final class StrictDriverPlans {
    private StrictDriverPlans() {}

    /** Starts a strict driver plan in status open. */
    public static StrictDriverPlan newStrictDriverPlan(String code, String name) {
        return new StrictDriverPlan(
                code,
                name,
                0,
                new HashMap<>(),
                0.0,
                "",
                0.0,
                "",
                "",
                "",
                false,
                StrictDriverPlanStatus.OPEN);
    }
}
