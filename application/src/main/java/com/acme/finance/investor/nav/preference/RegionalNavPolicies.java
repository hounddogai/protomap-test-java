package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;

public final class RegionalNavPolicies {
    private RegionalNavPolicies() {}

    /** Starts a regional nav policy in status open. */
    public static RegionalNavPolicy newRegionalNavPolicy(String code, String name) {
        return new RegionalNavPolicy(
                code,
                name,
                "",
                0,
                "",
                0.0,
                "",
                0,
                0.0,
                "",
                new ArrayList<>(),
                RegionalNavPolicyStatus.OPEN);
    }
}
