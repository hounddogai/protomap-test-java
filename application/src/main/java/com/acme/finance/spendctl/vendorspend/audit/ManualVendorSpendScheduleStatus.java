package com.acme.finance.spendctl.vendorspend.audit;

/** Where a manual vendor spend schedule is in its life cycle. */
public enum ManualVendorSpendScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualVendorSpendScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
