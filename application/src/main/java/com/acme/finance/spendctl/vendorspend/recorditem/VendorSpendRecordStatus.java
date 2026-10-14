package com.acme.finance.spendctl.vendorspend.recorditem;

/** Where a vendor spend record is in its life cycle. */
public enum VendorSpendRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VendorSpendRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
