package com.acme.finance.spendctl.vendorspend.adjustment;

/** Where a vendor spend adjustment is in its life cycle. */
public enum VendorSpendAdjustmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    VendorSpendAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
