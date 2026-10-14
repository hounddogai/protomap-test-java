package com.acme.finance.closeops.periodclose.closeestimate;

/** Where a weighted period close estimate is in its life cycle. */
public enum WeightedPeriodCloseEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedPeriodCloseEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
