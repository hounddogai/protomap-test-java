package com.acme.finance.spendctl.purchasecard.claim;

/** Where a batched purchase card adjustment is in its life cycle. */
public enum BatchedPurchaseCardAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedPurchaseCardAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
