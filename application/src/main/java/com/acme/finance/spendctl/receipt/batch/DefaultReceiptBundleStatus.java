package com.acme.finance.spendctl.receipt.batch;

/** Where a default receipt bundle is in its life cycle. */
public enum DefaultReceiptBundleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultReceiptBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
