package com.acme.finance.spendctl.vendorspend.variance;

/** Where a manual vendor spend variance is in its life cycle. */
public enum ManualVendorSpendVarianceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualVendorSpendVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
