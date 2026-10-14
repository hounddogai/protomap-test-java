package com.acme.finance.spendctl.vendorspend.spendvariance;

/** Where a default vendor spend plan is in its life cycle. */
public enum DefaultVendorSpendPlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultVendorSpendPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
