package com.acme.finance.leasing.renewal.forecast;

public final class RenewalPolicies {
    private RenewalPolicies() {}

    /** Starts a renewal policy in status open. */
    public static RenewalPolicy newRenewalPolicy(String code, String name) {
        return new RenewalPolicy(code, name, 0.0, 0.0, 0, 0, 0.0, "", "", 0.0, "", RenewalPolicyStatus.OPEN);
    }
}
