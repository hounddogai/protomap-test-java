package com.acme.finance.spendctl.purchasecard.schedule;

/** Where a purchase card mapping is in its life cycle. */
public enum PurchaseCardMappingStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PurchaseCardMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
