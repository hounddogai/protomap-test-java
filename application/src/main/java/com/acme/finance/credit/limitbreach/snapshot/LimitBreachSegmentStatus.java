package com.acme.finance.credit.limitbreach.snapshot;

/** Where a limit breach segment is in its life cycle. */
public enum LimitBreachSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LimitBreachSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
