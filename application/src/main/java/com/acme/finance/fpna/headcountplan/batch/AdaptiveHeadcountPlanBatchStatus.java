package com.acme.finance.fpna.headcountplan.batch;

/** Where a adaptive headcount plan batch is in its life cycle. */
public enum AdaptiveHeadcountPlanBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveHeadcountPlanBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
