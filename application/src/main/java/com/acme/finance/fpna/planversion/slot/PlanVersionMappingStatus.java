package com.acme.finance.fpna.planversion.slot;

/** Where a plan version mapping is in its life cycle. */
public enum PlanVersionMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PlanVersionMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
