package com.acme.finance.spendctl.receipt.draft;

/** Where a receipt profile is in its life cycle. */
public enum ReceiptProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ReceiptProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
