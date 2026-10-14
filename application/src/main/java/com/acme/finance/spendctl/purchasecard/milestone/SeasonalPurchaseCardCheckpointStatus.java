package com.acme.finance.spendctl.purchasecard.milestone;

/** Where a seasonal purchase card checkpoint is in its life cycle. */
public enum SeasonalPurchaseCardCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalPurchaseCardCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
