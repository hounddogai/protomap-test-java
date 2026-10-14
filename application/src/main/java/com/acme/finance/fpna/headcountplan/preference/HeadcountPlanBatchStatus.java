package com.acme.finance.fpna.headcountplan.preference;

/** Where a headcount plan batch is in its life cycle. */
public enum HeadcountPlanBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    HeadcountPlanBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
