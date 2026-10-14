package com.acme.finance.spendctl.vendorspend.request;

/** Where a vendor spend notice is in its life cycle. */
public enum VendorSpendNoticeStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    VendorSpendNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
