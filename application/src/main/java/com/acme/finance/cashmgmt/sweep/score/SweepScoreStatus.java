package com.acme.finance.cashmgmt.sweep.score;

/** Where a sweep score is in its life cycle. */
public enum SweepScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SweepScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
