package com.acme.finance.spendctl.receipt.allocation;

/** Where a receipt score is in its life cycle. */
public enum ReceiptScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReceiptScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
