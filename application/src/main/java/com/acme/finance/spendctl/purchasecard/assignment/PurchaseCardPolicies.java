package com.acme.finance.spendctl.purchasecard.assignment;

public final class PurchaseCardPolicies {
    private PurchaseCardPolicies() {}

    /** Starts a purchase card policy in status requested. */
    public static PurchaseCardPolicy newPurchaseCardPolicy(String code, String title) {
        return new PurchaseCardPolicy(code, title, "", 0, 0.0, 0, PurchaseCardPolicyStatus.REQUESTED);
    }
}
