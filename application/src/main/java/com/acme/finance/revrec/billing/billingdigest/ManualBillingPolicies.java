package com.acme.finance.revrec.billing.billingdigest;

public final class ManualBillingPolicies {
    private ManualBillingPolicies() {}

    /** Starts a manual billing policy in status created. */
    public static ManualBillingPolicy newManualBillingPolicy(String code, String title) {
        return new ManualBillingPolicy(code, title, false, "", 0, 0, ManualBillingPolicyStatus.CREATED);
    }
}
