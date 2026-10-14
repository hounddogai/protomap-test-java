package com.acme.finance.spendctl.receipt.baseline;

/** Where a receipt slot is in its life cycle. */
public enum ReceiptSlotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReceiptSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
