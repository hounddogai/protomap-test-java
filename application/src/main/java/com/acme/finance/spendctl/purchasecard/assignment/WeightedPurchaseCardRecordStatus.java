package com.acme.finance.spendctl.purchasecard.assignment;

/** Where a weighted purchase card record is in its life cycle. */
public enum WeightedPurchaseCardRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedPurchaseCardRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
