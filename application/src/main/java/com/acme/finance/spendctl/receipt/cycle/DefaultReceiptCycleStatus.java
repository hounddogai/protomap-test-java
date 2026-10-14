package com.acme.finance.spendctl.receipt.cycle;

/** Where a default receipt cycle is in its life cycle. */
public enum DefaultReceiptCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultReceiptCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
