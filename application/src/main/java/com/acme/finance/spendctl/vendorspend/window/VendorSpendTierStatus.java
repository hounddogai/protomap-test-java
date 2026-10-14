package com.acme.finance.spendctl.vendorspend.window;

/** Where a vendor spend tier is in its life cycle. */
public enum VendorSpendTierStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    VendorSpendTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
