package com.acme.finance.revrec.deferral.window;

/** Where a pending deferral checkpoint is in its life cycle. */
public enum PendingDeferralCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingDeferralCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
