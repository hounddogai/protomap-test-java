package com.acme.finance.fpna.headcountplan.target;

/** Where a headcount plan target is in its life cycle. */
public enum HeadcountPlanTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    HeadcountPlanTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
