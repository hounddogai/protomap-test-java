package com.acme.finance.spendctl.purchasecard.plan;

/** Where a purchase card metric is in its life cycle. */
public enum PurchaseCardMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PurchaseCardMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
