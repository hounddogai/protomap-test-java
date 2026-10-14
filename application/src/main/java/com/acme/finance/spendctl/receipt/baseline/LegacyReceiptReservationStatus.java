package com.acme.finance.spendctl.receipt.baseline;

/** Where a legacy receipt reservation is in its life cycle. */
public enum LegacyReceiptReservationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyReceiptReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
