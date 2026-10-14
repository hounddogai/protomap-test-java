package com.acme.finance.spendctl.vendorspend.plan;

/** Where a lenient vendor spend reservation is in its life cycle. */
public enum LenientVendorSpendReservationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientVendorSpendReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
