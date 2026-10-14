package com.acme.finance.spendctl.purchasecard.plan;

/** Where a purchase card notice is in its life cycle. */
public enum PurchaseCardNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PurchaseCardNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
