package com.acme.finance.spendctl.purchasecard.preference;

/** Where a default purchase card schedule is in its life cycle. */
public enum DefaultPurchaseCardScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultPurchaseCardScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
