package com.acme.finance.investor.nav.digest;

public final class NavPolicies {
    private NavPolicies() {}

    /** Starts a nav policy in status proposed. */
    public static NavPolicy newNavPolicy(String code, String name) {
        return new NavPolicy(code, name, "", 0, 0, 0.0, 0.0, NavPolicyStatus.PROPOSED);
    }
}
