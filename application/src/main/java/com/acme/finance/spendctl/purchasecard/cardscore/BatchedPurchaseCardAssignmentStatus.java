package com.acme.finance.spendctl.purchasecard.cardscore;

/** Where a batched purchase card assignment is in its life cycle. */
public enum BatchedPurchaseCardAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedPurchaseCardAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
