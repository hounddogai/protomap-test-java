package com.acme.finance.fpna.allocation.bundle;

/** Where a weighted allocation schedule is in its life cycle. */
public enum WeightedAllocationScheduleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedAllocationScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
