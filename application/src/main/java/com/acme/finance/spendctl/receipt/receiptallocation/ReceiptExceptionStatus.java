package com.acme.finance.spendctl.receipt.receiptallocation;

/** Where a receipt exception is in its life cycle. */
public enum ReceiptExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReceiptExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
