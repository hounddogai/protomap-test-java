package com.acme.finance.fpna.headcountplan.assignment;

/** Where a adaptive headcount plan checkpoint is in its life cycle. */
public enum AdaptiveHeadcountPlanCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveHeadcountPlanCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
