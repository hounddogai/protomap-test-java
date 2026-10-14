package com.acme.finance.spendctl.purchasecard.quota;

/** Where a purchase card record is in its life cycle. */
public enum PurchaseCardRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PurchaseCardRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
