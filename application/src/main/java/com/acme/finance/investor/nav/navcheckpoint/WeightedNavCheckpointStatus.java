package com.acme.finance.investor.nav.navcheckpoint;

/** Where a weighted nav checkpoint is in its life cycle. */
public enum WeightedNavCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedNavCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
