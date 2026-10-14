package com.acme.finance.closeops.accrual.policy;

public final class AccrualPolicies {
    private AccrualPolicies() {}

    /** Starts a accrual policy in status created. */
    public static AccrualPolicy newAccrualPolicy(String code, String title) {
        return new AccrualPolicy(code, title, "", "", false, "", 0.0, AccrualPolicyStatus.CREATED);
    }
}
