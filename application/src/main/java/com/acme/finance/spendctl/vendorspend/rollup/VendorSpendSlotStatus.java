package com.acme.finance.spendctl.vendorspend.rollup;

/** Where a vendor spend slot is in its life cycle. */
public enum VendorSpendSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VendorSpendSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
