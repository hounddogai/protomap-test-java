package com.acme.finance.spendctl.vendorspend.budget;

/** Where a vendor spend group is in its life cycle. */
public enum VendorSpendGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VendorSpendGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
