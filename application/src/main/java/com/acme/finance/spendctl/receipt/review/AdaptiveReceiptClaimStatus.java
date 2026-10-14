package com.acme.finance.spendctl.receipt.review;

/** Where a adaptive receipt claim is in its life cycle. */
public enum AdaptiveReceiptClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveReceiptClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
