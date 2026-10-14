package com.acme.finance.spendctl.purchasecard.assignment;

/** Where a purchase card assignment is in its life cycle. */
public enum PurchaseCardAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PurchaseCardAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
