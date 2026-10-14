package com.acme.finance.spendctl.vendorspend.schedule;

/** Where a vendor spend schedule is in its life cycle. */
public enum VendorSpendScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VendorSpendScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
