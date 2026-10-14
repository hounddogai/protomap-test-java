package com.acme.finance.fpna.headcountplan.ledger;

/** Where a headcount plan checkpoint is in its life cycle. */
public enum HeadcountPlanCheckpointStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    HeadcountPlanCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
