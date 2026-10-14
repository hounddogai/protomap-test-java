package com.acme.finance.leasing.renewal.renewalpolicy;

public final class FallbackRenewalPolicies {
    private FallbackRenewalPolicies() {}

    /** Starts a fallback renewal policy in status proposed. */
    public static FallbackRenewalPolicy newFallbackRenewalPolicy(String code, String label) {
        return new FallbackRenewalPolicy(code, label, 0, 0.0, "", 0.0, 0, "", FallbackRenewalPolicyStatus.PROPOSED);
    }
}
