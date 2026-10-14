package com.acme.finance.spendctl.purchasecard.profile;

/** Where a purchase card baseline is in its life cycle. */
public enum PurchaseCardBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PurchaseCardBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
