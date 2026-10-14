package com.acme.finance.spendctl.vendorspend.bundle;

/** Where a vendor spend profile is in its life cycle. */
public enum VendorSpendProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VendorSpendProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
