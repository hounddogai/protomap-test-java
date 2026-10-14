package com.acme.finance.credit.limitbreach.bundle;

import java.util.HashMap;

public final class LimitBreachPolicies {
    private LimitBreachPolicies() {}

    /** Starts a limit breach policy in status draft. */
    public static LimitBreachPolicy newLimitBreachPolicy(String code, String label) {
        return new LimitBreachPolicy(
                code,
                label,
                0.0,
                "",
                new HashMap<>(),
                0.0,
                0.0,
                "",
                LimitBreachPolicyStatus.DRAFT);
    }
}
