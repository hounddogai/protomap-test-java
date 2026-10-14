package com.acme.finance.spendctl.vendorspend.exception;

/** Where a legacy vendor spend record is in its life cycle. */
public enum LegacyVendorSpendRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyVendorSpendRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
