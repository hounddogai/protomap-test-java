package com.acme.finance.spendctl.purchasecard.assignment;

/** Where a purchase card policy is in its life cycle. */
public enum PurchaseCardPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PurchaseCardPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
