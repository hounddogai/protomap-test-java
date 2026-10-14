package com.acme.finance.cashmgmt.sweep.overrideitem;

/** Where a sweep request is in its life cycle. */
public enum SweepRequestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SweepRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
