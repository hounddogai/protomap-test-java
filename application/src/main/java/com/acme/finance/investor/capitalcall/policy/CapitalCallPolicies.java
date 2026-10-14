package com.acme.finance.investor.capitalcall.policy;

public final class CapitalCallPolicies {
    private CapitalCallPolicies() {}

    /** Starts a capital call policy in status open. */
    public static CapitalCallPolicy newCapitalCallPolicy(String code, String label) {
        return new CapitalCallPolicy(code, label, "", 0.0, "", 0, 0, "", 0.0, "", "", CapitalCallPolicyStatus.OPEN);
    }
}
