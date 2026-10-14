package com.acme.finance.spendctl.vendorspend.draft;

/** Where a vendor spend snapshot is in its life cycle. */
public enum VendorSpendSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VendorSpendSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
