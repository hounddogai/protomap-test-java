package com.acme.finance.spendctl.purchasecard.snapshot;

/** Where a strict purchase card schedule is in its life cycle. */
public enum StrictPurchaseCardScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictPurchaseCardScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
