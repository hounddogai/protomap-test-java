package com.acme.finance.spendctl.purchasecard.bundle;

/** Where a purchase card bundle is in its life cycle. */
public enum PurchaseCardBundleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PurchaseCardBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
