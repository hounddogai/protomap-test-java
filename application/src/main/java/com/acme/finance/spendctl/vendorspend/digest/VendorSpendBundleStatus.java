package com.acme.finance.spendctl.vendorspend.digest;

/** Where a vendor spend bundle is in its life cycle. */
public enum VendorSpendBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VendorSpendBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
