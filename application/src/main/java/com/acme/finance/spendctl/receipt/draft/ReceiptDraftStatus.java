package com.acme.finance.spendctl.receipt.draft;

/** Where a receipt draft is in its life cycle. */
public enum ReceiptDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ReceiptDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
