package com.acme.finance.spendctl.receipt.draft;

/** Where a pending receipt allocation is in its life cycle. */
public enum PendingReceiptAllocationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingReceiptAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
