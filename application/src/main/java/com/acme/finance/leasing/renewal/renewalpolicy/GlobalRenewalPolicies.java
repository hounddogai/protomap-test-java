package com.acme.finance.leasing.renewal.renewalpolicy;

public final class GlobalRenewalPolicies {
    private GlobalRenewalPolicies() {}

    /** Starts a global renewal policy in status draft. */
    public static GlobalRenewalPolicy newGlobalRenewalPolicy(String code, String name) {
        return new GlobalRenewalPolicy(code, name, 0, 0, 0.0, 0.0, 0.0, "", GlobalRenewalPolicyStatus.DRAFT);
    }
}
