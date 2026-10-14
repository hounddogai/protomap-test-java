package com.acme.finance.taxops.withholding.withholdingrule;

/** Where a lenient withholding slot is in its life cycle. */
public enum LenientWithholdingSlotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LenientWithholdingSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
