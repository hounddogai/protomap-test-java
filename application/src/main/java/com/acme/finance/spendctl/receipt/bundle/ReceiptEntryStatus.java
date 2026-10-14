package com.acme.finance.spendctl.receipt.bundle;

/** Where a receipt entry is in its life cycle. */
public enum ReceiptEntryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ReceiptEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
