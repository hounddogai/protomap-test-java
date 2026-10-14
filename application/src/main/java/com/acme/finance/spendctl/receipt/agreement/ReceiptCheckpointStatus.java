package com.acme.finance.spendctl.receipt.agreement;

/** Where a receipt checkpoint is in its life cycle. */
public enum ReceiptCheckpointStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReceiptCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
