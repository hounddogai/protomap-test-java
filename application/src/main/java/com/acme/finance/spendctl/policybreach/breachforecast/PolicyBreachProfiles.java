package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.HashMap;

public final class PolicyBreachProfiles {
    private PolicyBreachProfiles() {}

    /** Starts a policy breach profile in status planned. */
    public static PolicyBreachProfile newPolicyBreachProfile(String code, String title) {
        return new PolicyBreachProfile(
                code,
                title,
                "",
                new HashMap<>(),
                0,
                "",
                0,
                0.0,
                0,
                0.0,
                0.0,
                PolicyBreachProfileStatus.PLANNED);
    }
}
