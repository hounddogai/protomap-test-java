package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;

public final class StrictRenewalPolicies {
    private StrictRenewalPolicies() {}

    /** Starts a strict renewal policy in status draft. */
    public static StrictRenewalPolicy newStrictRenewalPolicy(String code, String title) {
        return new StrictRenewalPolicy(
                code,
                title,
                new ArrayList<>(),
                0.0,
                0,
                "",
                0,
                "",
                StrictRenewalPolicyStatus.DRAFT);
    }
}
