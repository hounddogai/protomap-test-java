package com.acme.finance.spendctl.vendorspend.digest;

/** Where a vendor spend digest is in its life cycle. */
public enum VendorSpendDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VendorSpendDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
