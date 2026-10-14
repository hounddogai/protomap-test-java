package com.acme.finance.closeops.elimination.variance;

import java.util.HashMap;

public final class RegionalEliminationPolicies {
    private RegionalEliminationPolicies() {}

    /** Starts a regional elimination policy in status proposed. */
    public static RegionalEliminationPolicy newRegionalEliminationPolicy(String code, String name) {
        return new RegionalEliminationPolicy(
                code,
                name,
                "",
                0,
                0.0,
                0,
                new HashMap<>(),
                "",
                "",
                "",
                RegionalEliminationPolicyStatus.PROPOSED);
    }
}
