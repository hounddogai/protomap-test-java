package com.acme.finance.revrec.billing.allocation;

public final class BillingPolicies {
    private BillingPolicies() {}

    /** Starts a billing policy in status requested. */
    public static BillingPolicy newBillingPolicy(String code, String label) {
        return new BillingPolicy(code, label, "", "", false, 0.0, "", 0.0, 0, 0.0, 0, BillingPolicyStatus.REQUESTED);
    }
}
