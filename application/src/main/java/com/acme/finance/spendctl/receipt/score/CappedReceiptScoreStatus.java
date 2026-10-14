package com.acme.finance.spendctl.receipt.score;

/** Where a capped receipt score is in its life cycle. */
public enum CappedReceiptScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedReceiptScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
