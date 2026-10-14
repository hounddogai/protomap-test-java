package com.acme.finance.taxops.withholding.slot;

/** Where a withholding slot is in its life cycle. */
public enum WithholdingSlotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WithholdingSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
