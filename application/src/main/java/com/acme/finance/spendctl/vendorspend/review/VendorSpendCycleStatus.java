package com.acme.finance.spendctl.vendorspend.review;

/** Where a vendor spend cycle is in its life cycle. */
public enum VendorSpendCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    VendorSpendCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
