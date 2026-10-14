package com.acme.finance.spendctl.receipt.quota;

/** Where a rolling receipt reservation is in its life cycle. */
public enum RollingReceiptReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingReceiptReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
