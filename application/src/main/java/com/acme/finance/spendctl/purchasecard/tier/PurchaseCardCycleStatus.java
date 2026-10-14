package com.acme.finance.spendctl.purchasecard.tier;

/** Where a purchase card cycle is in its life cycle. */
public enum PurchaseCardCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PurchaseCardCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
