package com.acme.finance.spendctl.receipt.quota;

/** Where a primary receipt manifest is in its life cycle. */
public enum PrimaryReceiptManifestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PrimaryReceiptManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
