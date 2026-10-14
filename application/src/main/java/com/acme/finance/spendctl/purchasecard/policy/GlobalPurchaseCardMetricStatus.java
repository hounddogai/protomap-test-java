package com.acme.finance.spendctl.purchasecard.policy;

/** Where a global purchase card metric is in its life cycle. */
public enum GlobalPurchaseCardMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalPurchaseCardMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
