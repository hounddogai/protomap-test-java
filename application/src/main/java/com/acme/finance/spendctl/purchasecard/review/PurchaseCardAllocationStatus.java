package com.acme.finance.spendctl.purchasecard.review;

/** Where a purchase card allocation is in its life cycle. */
public enum PurchaseCardAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PurchaseCardAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
