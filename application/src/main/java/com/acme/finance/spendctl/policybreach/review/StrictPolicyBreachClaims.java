package com.acme.finance.spendctl.policybreach.review;

import java.util.HashMap;

public final class StrictPolicyBreachClaims {
    private StrictPolicyBreachClaims() {}

    /** Starts a strict policy breach claim in status draft. */
    public static StrictPolicyBreachClaim newStrictPolicyBreachClaim(String code, String label) {
        return new StrictPolicyBreachClaim(
                code,
                label,
                "",
                0.0,
                false,
                new HashMap<>(),
                StrictPolicyBreachClaimStatus.DRAFT);
    }
}
