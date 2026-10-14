package com.acme.finance.spendctl.purchasecard.policy;

/** Where a pending purchase card policy is in its life cycle. */
public enum PendingPurchaseCardPolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingPurchaseCardPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
