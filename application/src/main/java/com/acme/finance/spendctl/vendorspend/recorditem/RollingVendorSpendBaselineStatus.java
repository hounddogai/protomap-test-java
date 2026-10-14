package com.acme.finance.spendctl.vendorspend.recorditem;

/** Where a rolling vendor spend baseline is in its life cycle. */
public enum RollingVendorSpendBaselineStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RollingVendorSpendBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
