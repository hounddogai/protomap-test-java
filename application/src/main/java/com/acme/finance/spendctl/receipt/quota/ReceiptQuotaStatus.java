package com.acme.finance.spendctl.receipt.quota;

/** Where a receipt quota is in its life cycle. */
public enum ReceiptQuotaStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ReceiptQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
