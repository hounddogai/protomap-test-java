package com.acme.finance.cashmgmt.sweep.profile;

/** Where a sweep cycle is in its life cycle. */
public enum SweepCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SweepCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
