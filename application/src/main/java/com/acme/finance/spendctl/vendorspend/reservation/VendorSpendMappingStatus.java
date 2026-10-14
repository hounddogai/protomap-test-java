package com.acme.finance.spendctl.vendorspend.reservation;

/** Where a vendor spend mapping is in its life cycle. */
public enum VendorSpendMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VendorSpendMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
