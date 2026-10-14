package com.acme.finance.spendctl.purchasecard.policy;

public final class PendingPurchaseCardPolicies {
    private PendingPurchaseCardPolicies() {}

    /** Starts a pending purchase card policy in status proposed. */
    public static PendingPurchaseCardPolicy newPendingPurchaseCardPolicy(String code, String label) {
        return new PendingPurchaseCardPolicy(code, label, "", "", 0, 0, PendingPurchaseCardPolicyStatus.PROPOSED);
    }
}
