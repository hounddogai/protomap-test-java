package com.acme.finance.spendctl.vendorspend.request;

/** Where a seasonal vendor spend schedule is in its life cycle. */
public enum SeasonalVendorSpendScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalVendorSpendScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
