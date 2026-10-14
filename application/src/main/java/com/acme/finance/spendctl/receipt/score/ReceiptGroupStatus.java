package com.acme.finance.spendctl.receipt.score;

/** Where a receipt group is in its life cycle. */
public enum ReceiptGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReceiptGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
