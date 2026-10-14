package com.acme.finance.credit.creditline.bundle;

/** Where a credit line bundle is in its life cycle. */
public enum CreditLineBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CreditLineBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
