package com.acme.finance.spendctl.vendorspend.draft;

/** Where a vendor spend draft is in its life cycle. */
public enum VendorSpendDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VendorSpendDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
