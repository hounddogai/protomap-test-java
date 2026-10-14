package com.acme.finance.spendctl.receipt.request;

/** Where a adaptive receipt request is in its life cycle. */
public enum AdaptiveReceiptRequestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveReceiptRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
