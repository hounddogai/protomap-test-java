package com.acme.finance.spendctl.vendorspend.variance;

/** Where a vendor spend reservation is in its life cycle. */
public enum VendorSpendReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VendorSpendReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
