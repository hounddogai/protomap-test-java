package com.acme.finance.revrec.deferral.baseline;

/** Where a capped deferral checkpoint is in its life cycle. */
public enum CappedDeferralCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedDeferralCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
