package com.acme.finance.spendctl.purchasecard.weightedcardtier;

/** Where a fallback purchase card policy is in its life cycle. */
public enum FallbackPurchaseCardPolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackPurchaseCardPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
