package com.acme.finance.spendctl.receipt.receiptscore;

/** Where a fallback receipt budget is in its life cycle. */
public enum FallbackReceiptBudgetStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackReceiptBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
