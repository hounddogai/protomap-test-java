package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public final class FallbackPurchaseCardPolicies {
    private FallbackPurchaseCardPolicies() {}

    /** Starts a fallback purchase card policy in status proposed. */
    public static FallbackPurchaseCardPolicy newFallbackPurchaseCardPolicy(String code, String name) {
        return new FallbackPurchaseCardPolicy(
                code,
                name,
                0.0,
                0.0,
                0.0,
                0,
                0,
                FallbackPurchaseCardPolicyStatus.PROPOSED);
    }
}
