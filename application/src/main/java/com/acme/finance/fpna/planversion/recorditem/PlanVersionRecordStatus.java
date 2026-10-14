package com.acme.finance.fpna.planversion.recorditem;

/** Where a plan version record is in its life cycle. */
public enum PlanVersionRecordStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PlanVersionRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
