package com.acme.finance.cashmgmt.sweep.score;

/** Where a weighted sweep variance is in its life cycle. */
public enum WeightedSweepVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedSweepVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
