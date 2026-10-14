package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.HashMap;

public final class ProvisionPlans {
    private ProvisionPlans() {}

    /** Starts a provision plan in status created. */
    public static ProvisionPlan newProvisionPlan(String code, String name) {
        return new ProvisionPlan(
                code,
                name,
                0.0,
                "",
                false,
                new HashMap<>(),
                new ArrayList<>(),
                "",
                0,
                0.0,
                0,
                ProvisionPlanStatus.CREATED);
    }
}
