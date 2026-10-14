package com.acme.finance.spendctl.vendorspend.request;

/** Where a vendor spend request is in its life cycle. */
public enum VendorSpendRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VendorSpendRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
