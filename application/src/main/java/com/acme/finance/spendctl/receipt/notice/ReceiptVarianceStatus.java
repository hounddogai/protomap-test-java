package com.acme.finance.spendctl.receipt.notice;

/** Where a receipt variance is in its life cycle. */
public enum ReceiptVarianceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ReceiptVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
