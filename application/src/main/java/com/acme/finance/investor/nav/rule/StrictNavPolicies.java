package com.acme.finance.investor.nav.rule;

public final class StrictNavPolicies {
    private StrictNavPolicies() {}

    /** Starts a strict nav policy in status proposed. */
    public static StrictNavPolicy newStrictNavPolicy(String code, String name) {
        return new StrictNavPolicy(
                code,
                name,
                0.0,
                0.0,
                0.0,
                "",
                0.0,
                0.0,
                "",
                0.0,
                0.0,
                StrictNavPolicyStatus.PROPOSED);
    }
}
