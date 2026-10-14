package com.acme.finance.spendctl.purchasecard.claim;

/** Where a purchase card claim is in its life cycle. */
public enum PurchaseCardClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PurchaseCardClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
