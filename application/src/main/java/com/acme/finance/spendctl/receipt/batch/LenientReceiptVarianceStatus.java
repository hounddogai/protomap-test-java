package com.acme.finance.spendctl.receipt.batch;

/** Where a lenient receipt variance is in its life cycle. */
public enum LenientReceiptVarianceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientReceiptVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
