package com.acme.finance.fpna.planversion.threshold;

/** Where a plan version notice is in its life cycle. */
public enum PlanVersionNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PlanVersionNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
