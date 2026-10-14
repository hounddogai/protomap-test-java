package com.acme.finance.closeops.elimination.slot;

/** Where a pending elimination slot is in its life cycle. */
public enum PendingEliminationSlotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingEliminationSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
