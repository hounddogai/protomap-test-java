package com.acme.finance.spendctl.receipt.receiptscore;

/** Where a primary receipt score is in its life cycle. */
public enum PrimaryReceiptScoreStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PrimaryReceiptScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
