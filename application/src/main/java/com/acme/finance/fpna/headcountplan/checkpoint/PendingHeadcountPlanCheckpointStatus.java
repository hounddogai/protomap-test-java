package com.acme.finance.fpna.headcountplan.checkpoint;

/** Where a pending headcount plan checkpoint is in its life cycle. */
public enum PendingHeadcountPlanCheckpointStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingHeadcountPlanCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
