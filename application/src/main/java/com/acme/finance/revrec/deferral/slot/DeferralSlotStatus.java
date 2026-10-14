package com.acme.finance.revrec.deferral.slot;

/** Where a deferral slot is in its life cycle. */
public enum DeferralSlotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DeferralSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
