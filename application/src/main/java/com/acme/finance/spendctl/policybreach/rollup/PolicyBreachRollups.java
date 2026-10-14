package com.acme.finance.spendctl.policybreach.rollup;

import java.util.HashMap;

public final class PolicyBreachRollups {
    private PolicyBreachRollups() {}

    /** Starts a policy breach rollup in status new. */
    public static PolicyBreachRollup newPolicyBreachRollup(String code, String label) {
        return new PolicyBreachRollup(
                code,
                label,
                0,
                0.0,
                0,
                new HashMap<>(),
                "",
                0,
                false,
                0.0,
                PolicyBreachRollupStatus.NEW);
    }
}
