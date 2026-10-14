package com.acme.finance.spendctl.purchasecard.review;

/** Where a purchase card milestone is in its life cycle. */
public enum PurchaseCardMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PurchaseCardMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
