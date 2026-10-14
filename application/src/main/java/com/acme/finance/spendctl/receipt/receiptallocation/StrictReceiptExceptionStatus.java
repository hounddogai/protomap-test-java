package com.acme.finance.spendctl.receipt.receiptallocation;

/** Where a strict receipt exception is in its life cycle. */
public enum StrictReceiptExceptionStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictReceiptExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
