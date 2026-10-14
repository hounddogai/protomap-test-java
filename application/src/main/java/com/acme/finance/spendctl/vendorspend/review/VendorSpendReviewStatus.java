package com.acme.finance.spendctl.vendorspend.review;

/** Where a vendor spend review is in its life cycle. */
public enum VendorSpendReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    VendorSpendReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
