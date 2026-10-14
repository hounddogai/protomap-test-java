package com.acme.finance.closeops.periodclose.slot;

/** Where a period close slot is in its life cycle. */
public enum PeriodCloseSlotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PeriodCloseSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
