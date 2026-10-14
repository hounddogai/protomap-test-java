package com.acme.finance.fpna.headcountplan.planbundle;

/** Where a primary headcount plan checkpoint is in its life cycle. */
public enum PrimaryHeadcountPlanCheckpointStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryHeadcountPlanCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
